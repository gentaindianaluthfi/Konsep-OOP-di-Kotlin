package id.ac.polbeng.GentaIndianaLuthfi.test_kelas

// Kelas Abstrak tidak bisa diinstansiasi langsung [cite: 822]
abstract class Vehicle(val name: String,
                       val color: String,
                       val weight: Double) {

    // Property abstrak yang wajib di-override oleh subclass [cite: 832]
    abstract var maxSpeed: Double

    // Method abstrak yang wajib diimplementasikan oleh subclass [cite: 823, 833]
    abstract fun start()
    abstract fun stop()
    abstract fun sound()

    // Method konkret (non-abstrak) yang bisa langsung digunakan [cite: 837]
    fun displayDetails() {
        println("Name: $name, Color: $color, Weight: $weight, Max Speed: $maxSpeed")
    }
}

class Car(name: String,
          color: String,
          weight: Double,
          override var maxSpeed: Double): Vehicle(name, color, weight) {

    override fun start() {
        println("Car Started")
    }

    override fun stop() {
        println("Car Stopped")
    }

    override fun sound() {
        println("Brum...brum...brumm!")
    }
}

class Motorcycle(name: String,
                 color: String,
                 weight: Double,
                 override var maxSpeed: Double): Vehicle(name, color, weight) {

    override fun start() {
        println("Bike Started")
    }

    override fun stop() {
        println("Bike Stopped")
    }

    override fun sound() {
        println("Preng...preng...preng!")
    } // Perbaikan: Menempatkan kurung kurawal penutup fungsi dengan benar [cite: 874]
}

fun main() {
    val car = Car("Ferrari 812 Superfast", "red", 1525.0, 339.60)
    val motorCycle = Motorcycle("Ducati 1098s", "red", 173.0, 271.0)

    car.displayDetails()
    motorCycle.displayDetails()

    println("--- Car Action ---")
    car.start()
    car.sound()
    car.stop()

    println("--- Motorcycle Action ---")
    motorCycle.start()
    motorCycle.sound()
    motorCycle.stop()
}