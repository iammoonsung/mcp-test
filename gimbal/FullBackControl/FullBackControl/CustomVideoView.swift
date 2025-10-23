import SwiftUI

struct CustomVideoView: View {
    
    let videoService = VideoService()
    //@Binding var capturedImage: UIImage?
    @State var isRecording = false
    
    //@Environment(\.presentationMode) private var presentationMode
    
    var body: some View {
        NavigationView{
            ZStack {
                VideoView(videoService: videoService) { result in
    //                switch result {
    //                case .success(let video):
    //                    if let data = video.path() {
    //                        //capturedImage = UIImage(data: data)
    //                        //presentationMode.wrappedValue.dismiss()
    //                    } else {
    //                        print("Error: no image data found")
    //                    }
    //                case .failure(let err):
    //                    print(err.localizedDescription)
    //                }
                }
                VStack {
                    
                    
                    Spacer()
                    
                    HStack {
                        if !isRecording {
                            Text("비디오")
                                .font(.title3)
                                .padding()
                                .foregroundColor(.yellow)
                            
                            NavigationLink(destination: CustomCameraView().navigationBarBackButtonHidden(true))
                            {
                                Text("카메라")
                                    .font(.title3)
                                    .padding()
                                    .foregroundColor(.white)
                            }
                        }
                    }
                    
                    HStack {
                        if !isRecording {
                            // Preview of taken photo
                            Button(action: {}) {
                                //                        if let previewImage = viewModel.recentImage {
                                //                            Image(uiImage: previewImage)
                                //                                .resizable()
                                //                                .scaledToFill()
                                //                                .frame(width: 75, height: 75)
                                //                                .clipShape(RoundedRectangle(cornerRadius: 15))
                                //                                .aspectRatio(1, contentMode: .fit)
                                //                        } else {
                                RoundedRectangle(cornerRadius: 15)
                                    .stroke(lineWidth: 3)
                                    .foregroundColor(.white)
                                    .frame(width: 75, height: 75)
                                //                        }
                            }
                            .padding()
                        }
                        
                        Spacer()
                        
                        Button(action: {
                            isRecording ? videoService.stopRecording() : videoService.startRecording()
                            isRecording.toggle()
                        }) {
                            Image(systemName: isRecording ? "stop.fill" : "circle.fill")
                                .resizable()
                                .frame(width: 75, height: 75) // Adjust the size as needed
                                .padding()
                            //.background(Color.white)
                                .foregroundColor(.red)
                                .cornerRadius(10)
                        }
                        .padding(.bottom)
                        
                        Spacer()
                        
                        if !isRecording {
                            Button(action: {
                                videoService.changePosition()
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
                }
            }
        }
    }
}
