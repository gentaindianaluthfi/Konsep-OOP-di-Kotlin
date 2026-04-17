package id.ac.polbeng.GentaIndianaLuthfi.test_kelas

class Outer {
    val a = "Outside Nested class."
    class Nested {
        val b = "Inside Nested class."
        fun callMe() = "Function call from inside Nested class."
    }
}

fun main() {
    // Mengakses member nested class menggunakan operator titik (.)
    println(Outer.Nested().b)
    val nested = Outer.Nested()
    println(nested.callMe())
}