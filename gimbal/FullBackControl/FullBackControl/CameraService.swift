//
//  CameraService.swift
//  FullBackControl
//
//  Created by 김문성 on 8/13/24.
//

import Foundation
import AVFoundation
import UIKit

class CameraService {
    
    var session: AVCaptureSession?
    var delegate: AVCapturePhotoCaptureDelegate?
    var deviceInput: AVCaptureDeviceInput? //for changePosition
    
    let output = AVCapturePhotoOutput()
    let previewLayer = AVCaptureVideoPreviewLayer()
    
    @Published var isFlashOn = false
    @Published var isSilentModeOn = false
    
    func start(delegate: AVCapturePhotoCaptureDelegate, completion: @escaping(Error?) -> ()) {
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
        case .restricted:
            break
        case .denied:
            break
        case .authorized:
            setupCamera(settingPosition: .back, completion: completion)
        @unknown default:
            break
        }
    }
    
    private func setupCamera(settingPosition: AVCaptureDevice.Position, completion: @escaping(Error?) -> ()) {
        let session = AVCaptureSession()
        if let device = AVCaptureDevice.default(.builtInWideAngleCamera, for: .video, position: settingPosition) {
            do {
                let input = try AVCaptureDeviceInput(device: device)
                self.deviceInput = input
                if session.canAddInput(input) {
                    session.addInput(input)
                }
                
                if session.canAddOutput(output) {
                    session.addOutput(output)
                }
                
                previewLayer.videoGravity = .resizeAspectFill
                previewLayer.session = session
                
                session.startRunning()
                self.session = session
            } catch {
                completion(error)
            }
            
        }
    }
    
    func capturePhoto(with settings: AVCapturePhotoSettings = AVCapturePhotoSettings()) {
        output.capturePhoto(with: settings, delegate: delegate!)
    }
    
    func savePhoto(_ imageData: Data) {
        guard let image = UIImage(data: imageData) else { return }
        UIImageWriteToSavedPhotosAlbum(image, nil, nil, nil)
        
        print("[Camera]: Photo's saved")
    }
    // 플래시 온오프
    func switchFlash() {
        isFlashOn.toggle()
    }
    
    // 무음모드 온오프
    func switchSilent() {
        isSilentModeOn.toggle()
    }
    
    func changePosition(){
        
        print("change position")
        guard let session = self.session else { return }
        
        session.stopRunning() // Stop the session
        
        session.beginConfiguration() // Begin session configuration
        
        // Remove the current input
        if let currentInput = self.deviceInput {
            session.removeInput(currentInput)
        }
        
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
        
        if let newDevice = AVCaptureDevice.default(.builtInWideAngleCamera, for: .video, position: preferredPosition) {
            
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
        if !session.outputs.contains(output) {
            if session.canAddOutput(output) {
                session.addOutput(output)
            }
        }
        
        session.commitConfiguration() // Commit the configuration
        session.startRunning() // Restart the session
    }
}
        
//        if let device = AVCaptureDevice.default(for: .video) {
//            do {
//                let input = try AVCaptureDeviceInput(device: device)
//                self.session?.beginConfiguration()
//                
//                if let inputs = session?.inputs as? [AVCaptureDeviceInput] {
//                    for input in inputs {
//                        session?.removeInput(input)
//                    }
//                } else {
//                    let input = try AVCaptureDeviceInput(device: device)
//                    if ((session?.canAddInput(input)) != nil) {
//                        session?.addInput(input)
//                    }
//                }
//                
//                if let connection =
//                    self.output.connection(with: .video) {
//                    if connection.isVideoStabilizationSupported {
//                        connection.preferredVideoStabilizationMode = .auto
//                    }
//                }
//                
//                if #unavailable(iOS 16.0) {
//                    output.isHighResolutionCaptureEnabled = true
//                }
//                output.maxPhotoQualityPrioritization = .quality
//                
//                self.session?.commitConfiguration()
//            } catch {
//                print("Error occured: \(error)")
//            }
//        }
//    }
//}
