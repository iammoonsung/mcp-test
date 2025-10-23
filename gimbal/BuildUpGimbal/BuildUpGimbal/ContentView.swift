//
//  ContentView.swift
//  BuildUpGimbal
//
//  Created by 김문성 on 8/23/24.
//

import SwiftUI

struct ContentView: View {
    @StateObject var viewModel = ContentViewModel()
    @State var isRecording = false
    
    var body: some View {
        ZStack {
            viewModel.preview?
                .frame(minWidth: 0, maxWidth: .infinity, minHeight: 0, maxHeight: .infinity)
                .edgesIgnoringSafeArea(.all)
            
            VStack {
                Spacer()
                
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
            
            //if isRecording{
            // Directional buttons placed on the top-left side
            VStack(spacing: 10) {
                // Up arrow
                Button(action: {
                    // Action for the up button
                }) {
                    Image(systemName: "arrow.up.circle.fill")
                        .resizable()
                        .frame(width: 50, height: 50)
                        .foregroundColor(.black)
                }
                
                // Left, Down, Right arrows in a horizontal stack
                HStack(spacing: 10) {
                    Button(action: {
                        // Action for the left button
                    }) {
                        Image(systemName: "arrow.left.circle.fill")
                            .resizable()
                            .frame(width: 50, height: 50)
                            .foregroundColor(.black)
                    }
                    
                    Circle()
                        .frame(width: 50, height: 50)
                        .foregroundColor(.black)
                    
                    
                    Button(action: {
                        // Action for the right button
                    }) {
                        Image(systemName: "arrow.right.circle.fill")
                            .resizable()
                            .frame(width: 50, height: 50)
                            .foregroundColor(.black)
                    }
                }
                
                Button(action: {
                    // Action for the down button
                }) {
                    Image(systemName: "arrow.down.circle.fill")
                        .resizable()
                        .frame(width: 50, height: 50)
                        .foregroundColor(.black)
                }
                
                Spacer()
            }
            .padding()
            .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .topLeading)
            
            
            // Zoom in and zoom out buttons placed on the bottom-left side
            VStack(spacing: 10) {
                Button(action: {
                    // Action for zoom in
                }) {
                    Text("-")
                        .padding()
                        .background(Color.gray)
                        .foregroundColor(.white)
                        .cornerRadius(10)
                        .rotationEffect(.degrees(90))
                }
                
                Button(action: {
                    // Action for zoom out
                }) {
                    Text("+")
                        .padding()
                        .background(Color.gray)
                        .foregroundColor(.white)
                        .cornerRadius(10)
                        .rotationEffect(.degrees(90))
                }
            }
            .padding()
            .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .bottomLeading)
        }
    
       // }
    }
}
struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
