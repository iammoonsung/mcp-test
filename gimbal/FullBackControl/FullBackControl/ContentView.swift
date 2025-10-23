//
//  ContentView.swift
//  FullBackControl
//
//  Created by 김문성 on 8/13/24.
//

import SwiftUI

struct ContentView: View {
    
    @State private var capturedImage: UIImage? = nil
    @State private var isCustomCameraViewPresented = false
    @State private var isCustomVideoViewPresented = false
    
    var body: some View {
        NavigationView{
            ZStack {
                //            if capturedImage != nil {
                //                Image(uiImage: capturedImage!)
                //                    .resizable()
                //                    .scaledToFill()
                //                    .ignoresSafeArea()
                //            } else {
                Color(UIColor.systemBackground)
                //            }
                
                
                VStack{
                    Spacer()
                    
                    //NavigationView {
                    HStack{
                        Image(systemName: "wave.3.right.circle.fill")
                            .font(.largeTitle)
                            .padding()
                            .background(Color.black)
                            .foregroundColor(.white)
                            .clipShape(Circle())
                        
                        //.padding(.bottom)
                        //                    .sheet(isPresented: $isCustomCameraViewPresented, content: {
                        //                        CustomCameraView(capturedImage: $capturedImage)
                        //                    })
                        
                        NavigationLink(destination: CustomCameraView(capturedImage: $capturedImage).navigationBarBackButtonHidden(true)){
                            Image(systemName: "camera.fill") //video.square.fill
                                .font(.largeTitle)
                                .padding()
                                .background(Color.black)
                                .foregroundColor(.white)
                                .clipShape(Circle())
                        }
                        //.padding(.bottom)
                        //                    .sheet(isPresented: $isCustomVideoViewPresented, content: {
                        //                        CustomVideoView()
                        //                    })
                    }
                    //}
                }
            }
        }
    }
}

#Preview {
    ContentView()
}
