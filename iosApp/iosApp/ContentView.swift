import UIKit
import SwiftUI
import shared

struct ComposeView: UIViewControllerRepresentable {
    @Binding var userLatitude: Double
    @Binding var userLongitude: Double

    func makeUIViewController(context: Context) -> UIViewController {
        Main_iosKt.mainViewController()
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {}
}

struct ContentView: View {
    @State private var userLatitude: Double = 12.952636
    @State private var userLongitude: Double = 77.653059

    var body: some View {
        ComposeView(userLatitude: $userLatitude, userLongitude: $userLongitude)
            .ignoresSafeArea(.keyboard) // Compose có trình xử lý bàn phím riêng
    }
}
