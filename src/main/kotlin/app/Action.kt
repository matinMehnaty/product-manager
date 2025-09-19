package app

import coroutines.WriteFileCoroutine
import entities.Product
import handler.ProductHandler

class Action {
    companion object {
        fun insertProduct(handler: ProductHandler, writer: WriteFileCoroutine) {
            println("لطفا مشخصات محصول را وارد کنید:")
            println("sku :")
            val sku = readLine()!!
            println("name :")
            val name = readLine()!!
            println("description :")
            val description = readLine()!!
            println("price :")
            val price = readLine()?.toInt()!!
            println("count :")
            val qty = readLine()?.toInt()!!
            val newProduct = Product(sku, name, description, price, qty)
            handler.addProduct(newProduct)
            println("successful")
            writer.write(handler.toJson())
        }

        fun increaseProductCount(handler: ProductHandler, writer: WriteFileCoroutine) {
            println("sku: ")
            val sku = readLine()!!
            println("count: ")
            val count = readLine()?.toInt()!!
            if (handler.increaseQuantity(sku, count)) {
                println("successful")
                writer.write(handler.toJson())
            } else {
                println("error in increase")
            }
        }

        fun decreaseProductCount(handler: ProductHandler, writer: WriteFileCoroutine) {
            println("sku: ")
            val sku = readLine()!!
            println("count: ")
            val count = readLine()?.toInt()!!
            if (handler.decreaseQuantity(sku, count)) {
                println("successful")
                writer.write(handler.toJson())
            } else {
                println("error in decrease")
            }
        }

        fun deleteProductCount(handler: ProductHandler, writer: WriteFileCoroutine) {
            println("sku: ")
            val sku = readLine()!!
            handler.removeProduct(sku)
            println("successful")
            writer.write(handler.toJson())
        }
    }
}