import Foundation
import AVFoundation
import Photos

class VideoService {
    
    var session: AVCaptureSession?
    var delegate: AVCaptureFileOutputRecordingDelegate?
    var deviceInput: AVCaptureDeviceInput? // for changePosition
    
    let output = AVCaptureMovieFileOutput()
    let previewLayer = AVCaptureVideoPreviewLayer()
    
    func start(delegate: AVCaptureFileOutputRecordingDelegate, completion: @escaping (Error?) -> ()) {
        self.delegate = delegate
        checkPermissions(completion: completion)
    }
    
    private func checkPermissions(completion: @escaping (Error?) -> ()) {
        switch AVCaptureDevice.authorizationStatus(for: .video) {
        case .notDetermined:
            AVCaptureDevice.requestAccess(for: .video) { [weak self] granted in
                guard granted else { return }
                DispatchQueue.main.async {
                    self?.setupCamera(settingPosition: .back, completion: completion)
                }
            }
        case .restricted, .denied:
            // Handle restricted or denied status
            break
        case .authorized:
            setupCamera(settingPosition: .back, completion: completion)
        @unknown default:
            break
        }
    }
    
    private func setupCamera(settingPosition: AVCaptureDevice.Position, completion: @escaping (Error?) -> ()) {
        let session = AVCaptureSession()
        if let device = AVCaptureDevice.default(.builtInWideAngleCamera, for: AVMediaType.video, position: settingPosition) {
            do {
                let input = try AVCaptureDeviceInput(device: device)
                
                if session.canAddInput(input) {
                    session.addInput(input)
                    self.deviceInput = input
                }
                
                if session.canAddOutput(output) {
                    session.addOutput(output)
                }
                
                previewLayer.videoGravity = .resizeAspectFill
                previewLayer.session = session
                
                DispatchQueue.global(qos: .background).async {
                    session.startRunning() // Start running on a background thread
                }
                
                self.session = session
            } catch {
                completion(error)
            }
        }
    }
    
    func startRecording() {
        guard let directoryPath = FileManager.default.urls(for: .documentDirectory, in: .userDomainMask).first else {
            print("Cannot access local file domain")
            return
        }
        
        let fileName = UUID().uuidString
        let filePath = directoryPath.appendingPathComponent(fileName).appendingPathExtension("mp4")
        
        output.startRecording(to: filePath, recordingDelegate: delegate!)
    }
    
    func stopRecording() {
        output.stopRecording()
    }
    
    func add(video path: URL, to album: PHAssetCollection, _ photoLibrary: PHPhotoLibrary) async throws -> Void {
        return try await photoLibrary.performChanges {
            guard
                let assetChangeRequest = PHAssetChangeRequest.creationRequestForAssetFromVideo(atFileURL: path),
                let placeholder = assetChangeRequest.placeholderForCreatedAsset,
                let albumChangeRequest = PHAssetCollectionChangeRequest(for: album)
            else {
                print("Cannot access to album")
                return
            }
            
            let enumeration = NSArray(object: placeholder)
            albumChangeRequest.addAssets(enumeration)
        }
    }
    
    func getAlbum(name: String, in photoLibrary: PHPhotoLibrary) throws -> PHAssetCollection {
        let fetchOptions = PHFetchOptions()
        fetchOptions.predicate = NSPredicate(format: "title = %@", name)
        
        let collection = PHAssetCollection.fetchAssetCollections(with: .album, subtype: .any, options: fetchOptions)
        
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
    
    func changePosition() {
        print("change position")
        guard let session = self.session else { return }
        
        DispatchQueue.global(qos: .background).async {
            session.stopRunning() // Stop the session on a background thread
            
            session.beginConfiguration() // Begin session configuration
            
            // Remove the current input
            if let currentInput = self.deviceInput {
                session.removeInput(currentInput)
            }
            
            // Determine the new camera position
            let currentPosition = self.deviceInput?.device.position
            let preferredPosition: AVCaptureDevice.Position
            
            switch currentPosition {
            case .unspecified, .none:
                print("unspecified or none")
                preferredPosition = .back
                
            case .front:
                print("current front")
                preferredPosition = .back
                
            case .back:
                print("current back")
                preferredPosition = .front
                
            @unknown default:
                print("unknown default")
                preferredPosition = .back
            }
            
            // Setup new input
            if let newDevice = AVCaptureDevice.default(.builtInWideAngleCamera, for: AVMediaType.video, position: preferredPosition) {
                do {
                    let newInput = try AVCaptureDeviceInput(device: newDevice)
                    if session.canAddInput(newInput) {
                        session.addInput(newInput)
                        self.deviceInput = newInput // Update the deviceInput
                    }
                } catch {
                    print("Error occurred while trying to switch camera: \(error)")
                    session.commitConfiguration()
                    return
                }
            } else {
                print("No device found for position: \(preferredPosition.rawValue)")
                session.commitConfiguration()
                return
            }
            
            // Reattach the output if necessary
            if !session.outputs.contains(self.output) {
                if session.canAddOutput(self.output) {
                    session.addOutput(self.output)
                }
            }
            
            session.commitConfiguration() // Commit the configuration
            session.startRunning() // Restart the session on a background thread
        }
    }
}
