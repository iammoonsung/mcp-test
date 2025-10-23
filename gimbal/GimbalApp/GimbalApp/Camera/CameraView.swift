import SwiftUI
import AVFoundation

struct CameraView: View {
    @ObservedObject var viewModel = CameraViewModel()
    @State var cameraPosition: AVCaptureDevice.Position = .back
    @State var isRecording = false

    var body: some View {
        ZStack {
            // Check if it's a preview context to skip camera configuration
            if ProcessInfo.processInfo.environment["XCODE_RUNNING_FOR_PREVIEWS"] == nil {
                viewModel.cameraPreview.ignoresSafeArea()
                    .onAppear {
                        viewModel.configure(cameraPosition: cameraPosition)
                    }
            } else {
                // Show a placeholder for the preview
                Color.black.edgesIgnoringSafeArea(.all)
            }
            
            VStack {
                HStack {
                    if viewModel.isCameraView {
                        // Shutter sound on/off
                        Button(action: { viewModel.switchFlash() }) {
                            Image(systemName: viewModel.isFlashOn ? "speaker.fill" : "speaker")
                                .foregroundColor(viewModel.isFlashOn ? .yellow : .white)
                        }
                        .padding(.horizontal, 30)
                        
                        // Flash on/off
                        Button(action: { viewModel.switchSilent() }) {
                            Image(systemName: viewModel.isSilentModeOn ? "bolt.fill" : "bolt")
                                .foregroundColor(viewModel.isSilentModeOn ? .yellow : .white)
                        }
                        .padding(.horizontal, 30)
                    }
                }
                .font(.system(size: 25))
                .padding()
                
                Spacer()
                
                HStack {
                    if !isRecording{
                        Button(action: {
                            viewModel.isCameraView = false
                        }) {
                            Text("Video")
                        }
                        
                        Button(action: {
                            viewModel.isCameraView = true
                        }) {
                            Text("Camera")
                        }
                    }
                }
                
                HStack {
                    if !isRecording {
                        // Preview of taken photo
                        Button(action: {}) {
                            if let previewImage = viewModel.recentImage {
                                Image(uiImage: previewImage)
                                    .resizable()
                                    .scaledToFill()
                                    .frame(width: 75, height: 75)
                                    .clipShape(RoundedRectangle(cornerRadius: 15))
                                    .aspectRatio(1, contentMode: .fit)
                            } else {
                                RoundedRectangle(cornerRadius: 15)
                                    .stroke(lineWidth: 3)
                                    .foregroundColor(.white)
                                    .frame(width: 75, height: 75)
                            }
                        }
                        .padding()
                    }
                    
                    Spacer()
                    
                    // Preview of taken photo or capture video
                    if viewModel.isCameraView {
                        Button(action: { viewModel.capturePhoto() }) {
                            Circle()
                                .stroke(lineWidth: 5)
                                .frame(width: 75, height: 75)
                                .padding()
                        }
                    } else {
                        Button(action: {
                            isRecording ? viewModel.stopRecording() : viewModel.startRecording()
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
                    }
                    
                    Spacer()
                    
                    if !isRecording {
                        // Switch front/rear camera
                        Button(action: { cameraPosition = viewModel.changeCamera(cameraPosition: cameraPosition) }) {
                            Image(systemName: "arrow.triangle.2.circlepath.camera")
                                .resizable()
                                .scaledToFit()
                                .frame(width: 50, height: 50)
                        }
                        .frame(width: 75, height: 75)
                        .padding()
                    }
                }
            }
            .foregroundColor(.white)
            .navigationBarBackButtonHidden(true)
        }
    }
}

struct CameraPreviewView: UIViewRepresentable {
    class VideoPreviewView: UIView {
        override class var layerClass: AnyClass {
            AVCaptureVideoPreviewLayer.self
        }
        
        var videoPreviewLayer: AVCaptureVideoPreviewLayer {
            return layer as! AVCaptureVideoPreviewLayer
        }
    }
    
    let session: AVCaptureSession
   
    func makeUIView(context: Context) -> VideoPreviewView {
        let view = VideoPreviewView()
        
        view.videoPreviewLayer.session = session
        view.backgroundColor = .black
        view.videoPreviewLayer.videoGravity = .resizeAspectFill
        view.videoPreviewLayer.cornerRadius = 0
        view.videoPreviewLayer.connection?.videoRotationAngle = 0

        return view
    }
    
    func updateUIView(_ uiView: VideoPreviewView, context: Context) {}
}

struct CameraView_Previews: PreviewProvider {
    static var previews: some View {
        CameraView()
            .previewLayout(.device)
            .previewDisplayName("Camera View")
            .background(Color.black)
    }
}
