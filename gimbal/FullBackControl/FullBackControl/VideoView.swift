//
//  CameraView.swift
//  FullBackControl
//
//  Created by 김문성 on 8/13/24.
//

import SwiftUI
import AVFoundation
import Photos

struct VideoView: UIViewControllerRepresentable {
    typealias UIViewControllerType = UIViewController
    
    let videoService: VideoService
    let didFinishRecordingTo: (Result<URL, Error>) -> ()
    
    func makeUIViewController(context: Context) -> UIViewController {
        
        videoService.start(delegate: context.coordinator) { err in
            if let err = err {
                didFinishRecordingTo(.failure(err))
                return
            }
        }
        
        let viewController = UIViewController()
        viewController.view.backgroundColor = .black
        viewController.view.layer.addSublayer(videoService.previewLayer)
        videoService.previewLayer.frame = viewController.view.bounds
        
        return viewController
    }
    
    func makeCoordinator() -> Coordinator {
        Coordinator(self, didFinishRecordingTo: didFinishRecordingTo)
    }
    
    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {
        
    }
    
    class Coordinator: NSObject, AVCaptureFileOutputRecordingDelegate {
        
        let parent: VideoView
        private var didFinishRecordingTo: (Result<URL, Error>) -> ()
        
        init(_ parent: VideoView, didFinishRecordingTo: @escaping (Result<URL, Error>) -> ()) {
            self.parent = parent
            self.didFinishRecordingTo = didFinishRecordingTo
        }
        
        func fileOutput(_ output: AVCaptureFileOutput, didFinishRecordingTo outputFileURL: URL, from connections: [AVCaptureConnection], error: Error?) {
            if let error = error {
                didFinishRecordingTo(.failure(error))
                return
            }
            
            Task {
                guard
                    case .authorized = await PHPhotoLibrary.requestAuthorization(for: .addOnly)
                else{
                    print("cannot gain authorization")
                    return
                }
                
                let library = PHPhotoLibrary.shared()
                let album = try parent.videoService.getAlbum(name: "YOUR_ALBUM_NAME", in: library)
                try await parent.videoService.add(video: outputFileURL, to: album, library)
            }
            
            didFinishRecordingTo(.success(outputFileURL))
        }
    }
}
