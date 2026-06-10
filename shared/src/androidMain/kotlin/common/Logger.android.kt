package common

actual object Logger {
    actual fun warn(tag: String, message: String) {
        android.util.Log.w(tag, message)
    }

    actual fun error(tag: String, message: String) {
        android.util.Log.e(tag, message)
    }
}