import app.Action
import app.Menu
import coroutines.ReadFileCoroutine
import coroutines.WriteFileCoroutine
import entities.Product
import handler.ProductHandler


fun main() {
    try {
        val writer = WriteFileCoroutine()
        val reader = ReadFileCoroutine()
        val handler = ProductHandler()

        reader.read {
            handler.fromJson(it)
        }

        while (true) {
            when (Menu.getMenu()) {
                1 -> {
                    handler.showAllProducts()
                }

                2 -> {
                    Action.insertProduct(handler, writer)
                }

                3 -> {
                    Action.increaseProductCount(handler, writer)
                }

                4 -> {
                    Action.decreaseProductCount(handler, writer)
                }

                5 -> {
                    Action.deleteProductCount(handler, writer)
                }

                0 -> {
                    println("خروج از برنامه")
                    return
                }
            }
        }
    } catch (e: Exception) {
        println(e)
    }
}





