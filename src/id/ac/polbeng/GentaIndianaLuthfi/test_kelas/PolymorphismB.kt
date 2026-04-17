package id.ac.polbeng.GentaIndianaLuthfi.test_kelas

open class MyBase {
    // Menggunakan 'open' agar bisa di-override oleh class anak
    open fun think() {
        println("Hey!! i am thinking")
    }
}

class MyDerived: MyBase() {
    // Menggunakan 'override' untuk menulis ulang fungsi dari base class
    override fun think() {
        println("I Am from Child")
    }
}

fun main() {
    val myBase = MyBase()
    myBase.think()

    var myDerived = MyDerived()
    myDerived.think()
}