package utils

import java.io.File

class FileUtility {
    companion object {
        suspend fun readFile(fileName: String, callBack: (String) -> Unit) {
            if (File(fileName).exists()) {
                File(fileName).forEachLine { callBack(it) }
            } else {
                println("no such file or directory")
            }
        }

        suspend fun appendToFile(fileName: String, text: String) {
            File(fileName).appendText("$text\r\n")
        }

        suspend fun write(fileName: String, text: String) {
            File(fileName).writeText("$text\r\n")
        }
    }
}