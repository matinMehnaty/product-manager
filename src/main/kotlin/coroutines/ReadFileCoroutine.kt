package coroutines

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import utils.FileUtility

class ReadFileCoroutine {
    private val fileName = "C:\\Users\\User\\Documents\\learn_kotlin\\Season12\\data.txt"

    fun read(callBack: (String) -> Unit) {
        GlobalScope.launch(Dispatchers.IO) {
            FileUtility.readFile(fileName, callBack)
        }
    }
}