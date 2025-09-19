package coroutines

import utils.FileUtility
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch


class WriteFileCoroutine {
    val fileName = "C:\\Users\\User\\Documents\\learn_kotlin\\Season12\\data.txt"

    fun write(text: String) {
        GlobalScope.launch(Dispatchers.IO) {
            FileUtility.write(fileName, text)
        }
    }

    fun append(text: String) {
        GlobalScope.launch(Dispatchers.IO) {
            FileUtility.appendToFile(fileName, text)
        }
    }
}