package common

expect object Logger {
    fun warn(tag: String, message: String)
    fun error(tag: String, message: String)
}
