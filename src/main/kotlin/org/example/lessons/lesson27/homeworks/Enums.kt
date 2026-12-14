package org.example.lessons.lesson27.homeworks

/*Задание 1
Создай Enum со статусами прохождения теста (passed, broken, failed).
*/
enum class TestStatus {
    PASSED,
    BROKEN,
    FAILED
}

/*
Создай Enum с типами жилой недвижимости для сайта аренды,
включая человекопонятные названия этих типов.
*/
enum class RealEstateType(val title: String) {
    HOME("Дом"),
    APARTMENT("Квартира"),
    STUDIO("Студия"),
    APARTMENTS("Апартаменты"),
    ROOM("Комната"),
    PENTHOUSE("Пентхаус")
}
/*
Создай Enum с планетами солнечной системы, включая расстояние до солнца в
 астрономических единицах и вес планеты.
*/
enum class Planet(val distance: Double, val mass: Double) {
    MERCURY (0.387,3.30e23),
    VENUS(0.723, 4.87e24),
    EARTH(1.00, 5.97e24),
    MARS(1.52, 6.42e23),
    JUPITER(5.20, 1.90e27),
    SATURN(9.58, 5.68e26),
    URANUS(19.20, 8.68e25),
    NEPTUNE(30.06, 1.02e26)
}

/*Задание 2
Создай функцию, которая выводит на печать человекочитаемые
названия типов недвижимости в порядке возрастания длины названия enum.
*/
fun ex1() {
    RealEstateType.entries
        .sortedBy { it.name.length }
        .forEach { println(it.title) }
}

/*Задание 3
Создай функцию, которая принимает лямбду без аргументов и возвращаемого значения
 и возвращает Enum со статусом прохождения теста в зависимости
 от того как выполнится принятая лямбда:
если без исключений - PASSED
если будет AssertionError - FAILED
прочие исключения - BROKEN
*/
fun checkTest(block: () -> Unit): TestStatus {
    return try {
        block()
        TestStatus.PASSED
    } catch (e: AssertionError) {
        TestStatus.FAILED
    } catch (e: Exception) {
        TestStatus.BROKEN
    }
}

/*Задание 4
Создай функцию, которая принимает лямбду и возвращает enum планеты.
Лямбда должна принимать планету и возвращать булево значение.
Лямбда здесь выступает в качестве фильтра, который должен
отфильтровать список всех планет по какому-либо признаку (расстояние или вес).
 Вернуть нужно первый элемент из отфильтрованного списка или
 выкинуть исключение если список пустой.
*/

fun findPlanet(predicate: (Planet) -> Boolean): Planet {
    return Planet.entries.firstOrNull(predicate)
        ?: throw NoSuchElementException("Нет планеты, удовлетворяющей условию")
}

fun main() {
    println("Задание 2:")
    ex1()

    println("\nЗадание 3:")
    println(checkTest { })
    println(checkTest { throw AssertionError("fail") })
    println(checkTest { throw IllegalStateException("boom") })

    println("\nЗадание 4:")
    println(findPlanet { it.distance > 10.0 })
    println(findPlanet { it.mass > 1e27 })
}