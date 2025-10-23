//
//  WebRTCManager.swift
//  BuildUpGimbal
//
//  Created by 김문성 on 8/25/24.
//

import Foundation
import WebRTC

class WebRTCManager: NSObject, RTCPeerConnectionDelegate {
    private var peerConnectionFactory: RTCPeerConnectionFactory!
    private var peerConnection: RTCPeerConnection!

    override init() {
        super.init()
        self.peerConnectionFactory = RTCPeerConnectionFactory()
        self.setupPeerConnection()
    }

    private func setupPeerConnection() {
        let configuration = RTCConfiguration()
        let constraints = RTCMediaConstraints(mandatoryConstraints: nil, optionalConstraints: nil)
        self.peerConnection = peerConnectionFactory.peerConnection(with: configuration, constraints: constraints, delegate: self)
    }

    func createOffer() {
        let constraints = RTCMediaConstraints(mandatoryConstraints: nil, optionalConstraints: nil)
        peerConnection.offer(for: constraints) { sdp, error in
            guard let sdp = sdp else {
                print("Failed to create offer: \(String(describing: error))")
                return
            }
            self.peerConnection.setLocalDescription(sdp, completionHandler: { error in
                // Handle local description set
            })
        }
    }

    func createAnswer() {
        let constraints = RTCMediaConstraints(mandatoryConstraints: nil, optionalConstraints: nil)
        peerConnection.answer(for: constraints) { sdp, error in
            guard let sdp = sdp else {
                print("Failed to create answer: \(String(describing: error))")
                return
            }
            self.peerConnection.setLocalDescription(sdp, completionHandler: { error in
                // Handle local description set
            })
        }
    }

    func handleRemoteSDP(sdp: RTCSessionDescription) {
        peerConnection.setRemoteDescription(sdp, completionHandler: { error in
            // Handle remote SDP
        })
    }

    func handleRemoteCandidate(candidate: RTCIceCandidate) {
        peerConnection.add(candidate)
    }

    // RTCPeerConnectionDelegate Methods
    func peerConnection(_ peerConnection: RTCPeerConnection, didChange stateChanged: RTCConnectionState) {
        print("Connection state changed: \(stateChanged)")
    }

    func peerConnection(_ peerConnection: RTCPeerConnection, didChange stateChanged: RTCIceConnectionState) {
        print("ICE connection state changed: \(stateChanged)")
    }

    func peerConnection(_ peerConnection: RTCPeerConnection, didChange stateChanged: RTCIceGatheringState) {
        print("ICE gathering state changed: \(stateChanged)")
    }

    func peerConnection(_ peerConnection: RTCPeerConnection, didAdd stream: RTCMediaStream) {
        print("Received media stream: \(stream)")
    }

    func peerConnection(_ peerConnection: RTCPeerConnection, didRemove stream: RTCMediaStream) {
        print("Removed media stream: \(stream)")
    }

    func peerConnection(_ peerConnection: RTCPeerConnection, didChange stateChanged: RTCDataChannelState) {
        print("Data channel state changed: \(stateChanged)")
    }

    func peerConnection(_ peerConnection: RTCPeerConnection, didGenerate remoteCandidate: RTCIceCandidate) {
        print("Received remote candidate: \(remoteCandidate)")
    }
}
