package id.ac.polbeng.GentaIndianaLuthfi.test_kelas

interface X {
    fun demoX() {
        println("demoX function")
    }
    fun funcX()
}

interface Y {
    fun demoY() {
        println("demoy function")
    }
    fun funcY()
}

class MyClassA: X, Y {
    override fun funcX() {
        println("Hello from X")
    }
    override fun funcY() {
        println("Hi from Y")
    }
}

fun main() {
    val obj = MyClassA()
    obj.demoX()
    obj.demoY()
    obj.funcX()
    obj.funcY()
}