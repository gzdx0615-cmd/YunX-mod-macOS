import AppKit
import Foundation
let args = CommandLine.arguments
let app = args[1], out = args[2]
try FileManager.default.createDirectory(atPath: out, withIntermediateDirectories: true)
func render(_ image: NSImage, _ name: String) throws -> [String: Any] {
    let n = 128
    let rep = NSBitmapImageRep(bitmapDataPlanes: nil, pixelsWide: n, pixelsHigh: n, bitsPerSample: 8, samplesPerPixel: 4, hasAlpha: true, isPlanar: false, colorSpaceName: .deviceRGB, bytesPerRow: n * 4, bitsPerPixel: 32)!
    NSGraphicsContext.saveGraphicsState()
    NSGraphicsContext.current = NSGraphicsContext(bitmapImageRep: rep)
    image.draw(in: NSRect(x: 0, y: 0, width: n, height: n), from: .zero, operation: .copy, fraction: 1)
    NSGraphicsContext.restoreGraphicsState()
    var left=n, right=0, top=n, bottom=0
    for y in 0..<n { for x in 0..<n {
        if rep.colorAt(x: x, y: y)!.alphaComponent > 0.9 {
            left=min(left,x);right=max(right,x);top=min(top,y);bottom=max(bottom,y)
        }
    }}
    let data = rep.representation(using: .png, properties: [:])!
    try data.write(to: URL(fileURLWithPath: out + "/" + name + ".png"))
    return ["name":name,"width":right-left+1,"height":bottom-top+1,"left":left,"top":top]
}
let own = try render(NSWorkspace.shared.icon(forFile: app), "Installed-icon")
let w = own["width"] as! Int
precondition(w >= 98 && w <= 110, "App icon tile has incorrect optical size: \(w)/128")
let finder = try render(NSWorkspace.shared.icon(forFile: "/System/Library/CoreServices/Finder.app"), "Finder-icon")
let fw = finder["width"] as! Int
precondition(abs(w-fw) <= 8, "App icon is too large relative to Finder: \(w) vs \(fw)")
let report = try JSONSerialization.data(withJSONObject: ["app":own,"finder":finder], options: [.prettyPrinted,.sortedKeys])
try report.write(to: URL(fileURLWithPath: out + "/icon-sizing.json"))
print(String(data: report, encoding: .utf8)!)
