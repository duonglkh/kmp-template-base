package common

actual object Logger {
    actual fun warn(tag: String, message: String) {
        println("⚠️ [$tag] $message")
    }

    actual fun error(tag: String, message: String) {
        println("⚠️ [$tag] $message")
    }
}
