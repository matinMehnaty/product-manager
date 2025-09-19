package handler

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import entities.Product
import java.lang.reflect.Type

class ProductHandler {
    companion object {
        val productList = mutableListOf<Product>()
    }

    fun showAllProducts() {
        if (productList.isEmpty()) println("محصولی موجود نیست")
        productList.forEach { println(it) }
    }

    fun toJson(): String {
        val gson = Gson()
        return gson.toJson(productList)
    }

    fun fromJson(json: String): List<Product> {
        val gson = Gson()
        val listType: Type = object : TypeToken<MutableList<Product>>() {}.type
        val result = gson.fromJson<List<Product>>(json, listType)
        productList.clear()
        productList.addAll(result)
        return productList
    }

    fun addProduct(product: Product) {
        productList.add(product)
    }

    fun removeProduct(sku: String) {
        productList.removeIf { it.sku.lowercase() == sku.lowercase() }
    }

    fun getProduct(sku: String): Product? {
        return productList.first { it.sku.lowercase() == sku.lowercase() }
    }

    fun increaseQuantity(sku: String, count: Int): Boolean {
        val product = getProduct(sku) ?: throw Exception("not found this sku")
        getProduct(sku)!!.quantity += count
        return true
    }

    fun decreaseQuantity(sku: String, count: Int): Boolean {
        val product = getProduct(sku) ?: throw Exception("not found this sku")
        if (product.quantity - count < 0) {
            throw Exception("تعداد وجود در انبار از $count کمتر است")
        }
        product.quantity -= count
        return true
    }
}