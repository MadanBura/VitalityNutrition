package utils

class Logger(private val className: String) {
    fun info(message: String) {
        println("[INFO] [$className] $message")
    }

    fun warn(message: String) {
        println("[WARN] [$className] $message")
    }

    fun error(message: String, throwable: Throwable? = null) {
        System.err.println("[ERROR] [$className] $message")
        throwable?.printStackTrace()
    }
}
