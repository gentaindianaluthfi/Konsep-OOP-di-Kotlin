package id.ac.polbeng.GentaIndianaLuthfi.test_kelas

// Menggunakan data class Student yang sudah ada di DataClassA.kt
fun main() {
    val meri = Student("Meri", 20)

    // Destructuring Declaration
    val (name, age) = meri
    println("Name = $name")
    println("Age = $age")
}