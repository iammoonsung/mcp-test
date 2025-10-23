//
//  CustomCameraView.swift
//  FullBackControl
//
//  Created by 김문성 on 8/13/24.
//

import SwiftUI
import AVFoundation

struct CustomCameraView: View {
    
    let cameraService = CameraService()
    
    @Binding var capturedImage: UIImage?
    //@State private var capturedImage: UIImage? = nil
    
    @Environment(\.presentationMode) private var presentationMode
    
    var body: some View {
        NavigationView {
            ZStack {
                Color.black
                    .ignoresSafeArea()
                
                VStack{
                    
                    Rectangle()
                        .fill(Color.black)
                        .frame(height: 10)
                    
                    HStack {
                        // Shutter sound on/off
                        Button(action: { cameraService.switchFlash() }) {
                            Image(systemName: cameraService.isFlashOn ? "speaker.fill" : "speaker")
                                .foregroundColor(cameraService.isFlashOn ? .yellow : .white)
                        }
                        .padding(.horizontal, 30)
                        
                        // Flash on/off
                        Button(action: { cameraService.switchSilent() }) {
                            Image(systemName: cameraService.isSilentModeOn ? "bolt.fill" : "bolt")
                                .foregroundColor(cameraService.isSilentModeOn ? .yellow : .white)
                        }
                        .padding(.horizontal, 30)
                        
                    }
                    .font(.system(size: 25))
                    .padding()
                    
                    
                    CameraView(cameraService: cameraService) { result in
                        switch result {
                        case .success(let video):
                            if let data = video.path() {
                                capturedImage = UIImage(data: data)
                            } else {
                                print("Error: no image data found")
                            }
                        case .failure(let error):
                            print(err.localizedDescription)
                            
                    }
                        //.aspectRatio(3/4, contentMode: .fit)
                    
                    ZStack {
                        Rectangle()
                            .fill(Color.black)
                            .ignoresSafeArea()
                        
                        VStack {
                            
                            HStack {
                                NavigationLink(destination: CustomVideoView().navigationBarBackButtonHidden(true))
                                {
                                    Text("비디오")
                                        .font(.title3)
                                        .padding()
                                        .foregroundColor(.white)
                                }
                                
                                Text("카메라")
                                    .font(.title3)
                                    .padding()
                                    .foregroundColor(.yellow)
                            }
                            
                            HStack {
                                
                                // Preview of taken photo
                                Button(action: {}) {
                                    if capturedImage != nil {
                                        Image(uiImage: capturedImage!)
                                            .resizable()
                                            .scaledToFill()
                                            .frame(width: 75, height: 75)
                                            .clipShape(RoundedRectangle(cornerRadius: 15))
                                            .aspectRatio(1, contentMode: .fit)
                                    } else {
                                        // ✅ linewidth 살짝 수정
                                        RoundedRectangle(cornerRadius: 15)
                                            .stroke(lineWidth: 3)
                                            .foregroundColor(.white)
                                            .frame(width: 75, height: 75)
                                    }
                                }
                                .padding()
                                
                                Spacer()
                                
                                Button(action: {
                                    cameraService.capturePhoto()
                                }, label:{
                                    Image(systemName: "circle")
                                        .font(.system(size: 72))
                                        .foregroundColor(.white)
                                })
                                .padding(.bottom)
                                
                                Spacer()
                                
                                Button(action: {
                                    cameraService.changePosition()
                                }, label:{
                                    Image(systemName: "arrow.triangle.2.circlepath.camera")
                                        .resizable()
                                        .scaledToFit()
                                        .frame(width: 50, height: 50)
                                })
                                .frame(width: 75, height: 75)
                                .padding()
                            }
                        }
                        .padding(.top, 20)
                    }
                    .frame(height: 150)
                }
            }
            .navigationBarHidden(true)
        }
    }
}
