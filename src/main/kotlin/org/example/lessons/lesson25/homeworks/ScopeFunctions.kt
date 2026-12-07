package org.example.lessons.lesson25.homeworks

class Person(val name: String, val age: Int) {
    var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
    var email: String = ""
    var department: String = "General"
}

// Задание 1. Функция высшего порядка
fun timeTracker(block: () -> Unit): Long {
    val start = System.currentTimeMillis()
    block()
    return System.currentTimeMillis() - start
}

// функция для Задания 3
fun printPerson(person: Person) {
    with(person) {
        println("$name, $age лет, email: $email")
    }
}

// Задание 6
fun Person?.toEmployee(position: String): Employee? =
    this?.let { Employee(it.name, it.age, position) }

fun main() {
    // Задание 1
    val ms = timeTracker {
        val list = List(10000000) { (0..10000).random() }
        list.sorted()
    }
    println("Время: $ms мс")

    // Задание 2
    val emp1 = Employee("John", 30, "Developer").apply {
        email = "john@mail.com"
        department = "IT"
    }
    println("${emp1.name} ${emp1.email} ${emp1.department}")

    // Задание 3
    val person1 = Person("Alice", 25).also {
        it.email = "alice@mail.com"
        printPerson(it)
    }

    // Задание 4
    val person2 = Person("Bob", 40)
    val emp2 = with(person2) {
        Employee(name, age, "Manager")
    }
    println("${emp2.name} ${emp2.position}")

    // Задание 5
    val person3 = Person("Charlie", 35)
    val emp3 = person3.run {
        Employee(name, age, "Director")
    }
    println("${emp3.name} ${emp3.position}")

    // Задание 6
    val person4: Person? = Person("Dave", 28)
    println(person4.toEmployee("Team Lead")?.name)

    val person5: Person? = null
    println(person5.toEmployee("Intern"))
}