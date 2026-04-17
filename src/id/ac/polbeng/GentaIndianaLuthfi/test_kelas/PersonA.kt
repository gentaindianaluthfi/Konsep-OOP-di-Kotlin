package id.ac.polbeng.GentaIndianaLuthfi.test_kelas

class PersonA (_firstName: String, lastName: String, _age: Int) {
    var firstName: String
    var lastName: String
    var age: Int

    init {
        firstName = _firstName
        this.lastName = lastName
        age = _age
    }
}

fun main(){
    val budi = PersonA("Budi", "Gunawan", 21)
    println("Name ${budi.firstName} ${budi.lastName}")
    println("Age: ${budi.age}")
}