package app

class Menu {
    companion object {
        fun getMenu(): Int {
            println("=============================")
            println("انتخاب کنید :")
            println("نمایش محصولات {1}")
            println("درج محصول {2}")
            println("افزایش تعداد {3}")
            println("کاهش تعداد {4}")
            println("حذف محصول {5}")
            println("خروج از برنامه {0}")
            return readLine()?.toInt()!!
        }
    }
}