package entities

import com.google.gson.Gson

data class Product(
    val sku: String,
    val name: String,
    val description: String,
    val price: Int,
    var quantity: Int
) {
    fun toJson(): String {
        val gson = Gson()
        return gson.toJson(this)
    }

    companion object{
        fun fromJson(json: String): Product? {
            val gson = Gson()
            val model = gson.fromJson<Product>(json, Product::class.java)
            return model
        }
    }
}
