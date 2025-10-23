import PackageDescription

let package = Package(
    name: "Aespa",
    platforms: [.iOS(.v14)],
    products: [
        .library(
            name: "Aespa",
            targets: ["Aespa"]),
    ],
    dependencies: [],
    targets: [
        .target(
            name: "Aespa",
            dependencies: [])
    ]
)
