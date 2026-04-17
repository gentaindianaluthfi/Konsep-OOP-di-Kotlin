package id.ac.polbeng.GentaIndianaLuthfi.test_kelas

private class PrivateExample {
    private val i = 1
    private fun doSomething() {
        println("Welcome to Private access!")
        println("Private Access: $i")
    }
    fun callDoSomething() {
        doSomething()
    }
}

open class C() {
    protected val i = 1
}

class D : C() {
    fun getValue(): Int {
        println("Welcome to Protected access!")
        return i
    }
}

class InternalExample {
    internal val i = 1
    internal fun doSomething() {
        println("Welcome to Internal access!")
        println("Internal Access: $i")
    }
}

class PublicExample {
    val i = 1
    fun doSomething() {
        println("Welcome to Public access!")
        println("Public Access $i")
    }
}

fun main() {
    val objPrivate = PrivateExample()
    objPrivate.callDoSomething()

    val objProtected = D()
    println("Protected Access: ${objProtected.getValue()}")

    val objInternal = InternalExample()
    objInternal.doSomething()

    val objPublic = PublicExample()
    objPublic.doSomething()
}