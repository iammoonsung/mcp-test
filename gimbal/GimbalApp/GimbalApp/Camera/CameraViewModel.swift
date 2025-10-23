//
//  CameraViewModel.swift
//  SwiftUI_JJaseCam
//
//  Created by 이영빈 on 2021/09/24.
//

import SwiftUI
import AVFoundation
import Combine
import Photos
import Foundation
import OSLog

class CameraViewModel: ObservableObject {
    private let model: Camera
    private let session: AVCaptureSession
    private var subscriptions = Set<AnyCancellable>()
    let cameraPreview: AnyView
    let logger = Logger()

    @Published var recentImage: UIImage?
    @Published var isFlashOn = false
    @Published var isSilentModeOn = false
    @Published var isCameraView: Bool = true
    
    
    // 초기 세팅
    func configure(cameraPosition: AVCaptureDevice.Position) {
        model.requestAndCheckPermissions(cameraPosition: cameraPosition)
    }
    
    // 플래시 온오프
    func switchFlash() {
        isFlashOn.toggle()
    }
    
    // 무음모드 온오프
    func switchSilent() {
        isSilentModeOn.toggle()
    }
    
    // 사진 촬영
    func capturePhoto() {
        model.capturePhoto()
        logger.log("[CameraViewModel]: Photo captured!")
    }
    
    // 동영상 촬영 시작
    func startRecording() {
        model.startRecording()
        logger.log("Start Recording")
    }
    
    //동영상 촬영 종료
    func stopRecording() {
        model.stopRecording()
        logger.log("Stop Recording")
    }
    
    // 전후면 카메라 스위칭
    func changeCamera(cameraPosition: AVCaptureDevice.Position) -> AVCaptureDevice.Position {
        logger.log("[CameraViewModel]: Camera changed!")
        print("[CameraViewModel]: Camera changed!")
        return model.changeCamera(cameraPosition: cameraPosition)
    }
    
    init() {
        model = Camera()
        session = model.session
        cameraPreview = AnyView(CameraPreviewView(session: session))
        
        model.$recentImage.sink { [weak self] (photo) in
            guard let pic = photo else { return }
            self?.recentImage = pic
        }
        .store(in: &self.subscriptions)
    }
}

