//
//  Camera.swift
//  SwiftUI_JJaseCam
//
//  Created by 이영빈 on 2021/09/24.
//

import Photos
import SwiftUI
import AVFoundation
import OSLog

class Camera: NSObject, ObservableObject {
    var session = AVCaptureSession()
    var videoDeviceInput: AVCaptureDeviceInput!
    private var currentInput: AVCaptureDeviceInput?
    let output = AVCapturePhotoOutput()
    let movieOutput = AVCaptureMovieFileOutput()
    var photoData = Data(count: 0)

    @Published var recentImage: UIImage?

    let logger = Logger()
    
    // 카메라 셋업 과정을 담당하는 함수,
    func setUpCamera(cameraPosition: AVCaptureDevice.Position) -> AVCaptureDevice.Position {
        logger.log("setting start")
        if let device = AVCaptureDevice.default(.builtInWideAngleCamera,
                                                for: .video, position: cameraPosition) {
            
            
//            do{
//                try session = session
//                    .addMovieInput()
//                    .addMovieFileOutput()
//            }
//            catch{
//                logger.log("error video setting")
//            }
            
            do { // 카메라가 사용 가능하면 세션에 input과 output을 연결
                session.beginConfiguration()
                
                if let currentInput = currentInput { // 카메라 전환시 기존 연결 해제
                    self.session.removeInput(currentInput)
                }
                videoDeviceInput = try AVCaptureDeviceInput(device: device)
                if session.canAddInput(videoDeviceInput) {
                    logger.log("add photo input")
                    session.addInput(videoDeviceInput)
                    self.currentInput = videoDeviceInput
                }
                if session.canAddOutput(output) {
                    logger.log("add photo output")
                    session.addOutput(output)
                    // Handling deprecation by using maxPhotoDimensions
                    if #unavailable(iOS 16.0) {
                        output.isHighResolutionCaptureEnabled = true
                    }
                    output.maxPhotoQualityPrioritization = .quality
                }
                
                if session.canAddOutput(movieOutput) {
                    logger.log("add video output")
                    session.addOutput(movieOutput)
//                    if #unavailable(iOS 16.0) {
//                        output.isHighResolutionCaptureEnabled = true
//                    }
//                    output.maxPhotoQualityPrioritization = .quality
                } else {
                    throw VideoError.device(reason: .unableToSetOutput)
                }
                
                session.commitConfiguration()
                
                session.startRunning() // 세션 시작
            } catch {
                print(error) // 에러 프린트
            }
        }
        return cameraPosition
    }
    
    func requestAndCheckPermissions(cameraPosition: AVCaptureDevice.Position) {
        // 카메라 권한 상태 확인
        switch AVCaptureDevice.authorizationStatus(for: .video) {
        case .notDetermined:
            // 권한 요청
            AVCaptureDevice.requestAccess(for: .video) { [weak self] authStatus in
                if authStatus {
                    DispatchQueue.main.async {
                        self?.setUpCamera(cameraPosition: cameraPosition)
                    }
                }
            }
        case .restricted:
            break
        case .authorized:
            // 이미 권한 받은 경우 셋업
            setUpCamera(cameraPosition: cameraPosition)
        default:
            // 거절했을 경우
            logger.log("Permession declined")
        }
    }
    
    func capturePhoto() {
        // 사진 옵션 세팅
        let photoSettings = AVCapturePhotoSettings()
        
        self.output.capturePhoto(with: photoSettings, delegate: self)
        logger.log("[Camera]: Photo's taken")
    }
    
    func changeCamera(cameraPosition: AVCaptureDevice.Position) -> AVCaptureDevice.Position {
        let newPosition = cameraPosition == .back ? AVCaptureDevice.Position.front : .back
        //cameraPosition = newPosition
        return setUpCamera(cameraPosition: newPosition)
    }
    
    func savePhoto(_ imageData: Data) {
        guard let image = UIImage(data: imageData) else { return }
        UIImageWriteToSavedPhotosAlbum(image, nil, nil, nil)
        
        // 사진 저장하기
        logger.log("[Camera]: Photo's saved")
    }
    
    func startRecording() {
        guard let movieOutput = session.movieFileOutput else {
            logger.log("Cannot find movie file output")
            print("Cannot find movie file output")
            return
        }
        
        guard
            let directoryPath = FileManager.default.urls(for: .documentDirectory, in: .userDomainMask).first
        else {
            logger.log("Cannot access local file domain")
            return
        }
        
        let fileName = UUID().uuidString

        let filePath = directoryPath
            .appendingPathComponent(fileName)
            .appendingPathExtension("mp4")
        movieOutput.startRecording(to: filePath, recordingDelegate: self)
    }
    
    func stopRecording() {
        guard let movieOutput = session.movieFileOutput else {
            logger.log("Cannot find movie file output")
            return
        }
        
        movieOutput.stopRecording()
    }
}

extension Camera: AVCapturePhotoCaptureDelegate {
    func photoOutput(_ output: AVCapturePhotoOutput, willBeginCaptureFor resolvedSettings: AVCaptureResolvedPhotoSettings) {
    }
    
    func photoOutput(_ output: AVCapturePhotoOutput, willCapturePhotoFor resolvedSettings: AVCaptureResolvedPhotoSettings) {

    }
    
    func photoOutput(_ output: AVCapturePhotoOutput, didCapturePhotoFor resolvedSettings: AVCaptureResolvedPhotoSettings) {
    }
    
    func photoOutput(_ output: AVCapturePhotoOutput, didFinishProcessingPhoto photo: AVCapturePhoto, error: Error?) {
        guard let imageData = photo.fileDataRepresentation() else { return }
        self.recentImage = UIImage(data: imageData)
        self.savePhoto(imageData)
        
        logger.log("[CameraModel]: Capture routine's done")
    }
}

extension Camera: AVCaptureFileOutputRecordingDelegate {
    func fileOutput(_ output: AVCaptureFileOutput, didFinishRecordingTo outputFileURL: URL, from connections: [AVCaptureConnection], error: Error?) {
        logger.log("Video record is finished!")
        
        // ADDED
        Task {
            guard
                case .authorized = await PHPhotoLibrary.requestAuthorization(for: .addOnly)
            else {
                logger.log("Cannot gain authorization")
                return
            }
            
            let library = PHPhotoLibrary.shared()
            let album = try getAlbum(name: "YOUR_ALBUM_NAME", in: library)
            try await add(video: outputFileURL, to: album, library)
        }
    }
}

extension Camera {
    /// Add the video to the app's album roll
    func add(video path: URL, to album: PHAssetCollection, _ photoLibrary: PHPhotoLibrary) async throws -> Void {
        return try await photoLibrary.performChanges {
            guard
                let assetChangeRequest = PHAssetChangeRequest.creationRequestForAssetFromVideo(atFileURL: path),
                let placeholder = assetChangeRequest.placeholderForCreatedAsset,
                let albumChangeRequest = PHAssetCollectionChangeRequest(for: album)
            else {
                self.logger.log("Cannot access to album")
                return
            }
            
            let enumeration = NSArray(object: placeholder)
            albumChangeRequest.addAssets(enumeration)
        }
    }
    
    func getAlbum(name: String, in photoLibrary: PHPhotoLibrary) throws -> PHAssetCollection {
        let fetchOptions = PHFetchOptions()
        fetchOptions.predicate = NSPredicate(format: "title = %@", name)
        
        let collection = PHAssetCollection.fetchAssetCollections(
            with: .album, subtype: .any, options: fetchOptions
        )

        if let album = collection.firstObject {
            return album
        } else {
            try createAlbum(name: name, in: photoLibrary)
            return try getAlbum(name: name, in: photoLibrary)
        }
    }
    
    func createAlbum(name: String, in photoLibrary: PHPhotoLibrary) throws {
        try photoLibrary.performChangesAndWait {
            PHAssetCollectionChangeRequest.creationRequestForAssetCollection(withTitle: name)
        }
    }
}

extension AVCaptureSession {
    var movieFileOutput: AVCaptureMovieFileOutput? {
        let output = self.outputs.first as? AVCaptureMovieFileOutput
    
        return output
    }
    
    func addMovieInput() throws -> Self {
        // Add video input
        guard let videoDevice = AVCaptureDevice.default(for: AVMediaType.video) else {
            throw VideoError.device(reason: .unableToSetInput)
        }
        
        let videoInput = try AVCaptureDeviceInput(device: videoDevice)
        guard self.canAddInput(videoInput) else {
            throw VideoError.device(reason: .unableToSetInput)
        }
        
        self.addInput(videoInput)
        
        return self
    }
    
    func addMovieFileOutput() throws -> Self {
        guard self.movieFileOutput == nil else {
            // return itself if output is already set
            return self
        }
        let fileOutput = AVCaptureMovieFileOutput()
        guard self.canAddOutput(fileOutput) else {
            throw VideoError.device(reason: .unableToSetOutput)
        }
        
        self.addOutput(fileOutput)
        
        return self
    }
}
