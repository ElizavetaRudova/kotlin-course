package org.example.lessons.lesson28.homeworks

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.OffsetDateTime
import java.time.Period
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.time.temporal.Temporal

private val boomerFrom = LocalDate.of(1946, 1, 1)
private val boomerTo = LocalDate.of(1964, 12, 31)
private val zoomerFrom = LocalDate.of(1997, 1, 1)
private val zoomerTo = LocalDate.of(2012, 12, 31)

fun main() {
    // Создай текущую метку времени и выведи её на печать (чтобы ещё раз запомнить название этого класса)
    val instantNow = Instant.now()
    println(instantNow)

    // Создай дату своего дня рождения.
    val birthday = LocalDate.of(1992, 12, 17)

    // Создай период между датой своего рождения и текущей датой. Выведи на печать количество лет из этого периода.
    val period = Period.between(birthday, LocalDate.now())
    println(period.years)

    // Создай объекты дат и / или времени которые мы изучили и по очереди передай их в метод созданный выше. Не используй в них метод now()
    val date = LocalDate.of(2025, 4, 5)
    val time = LocalTime.of(15, 45, 12)
    val dateTime = LocalDateTime.of(2024, 4, 1, 9, 0, 0)
    val zonedDateTime = ZonedDateTime.of(2024, 2, 26, 10, 0, 0, 0, ZoneId.of("Europe/Madrid"))
    val offsetDateTime = OffsetDateTime.of(LocalDateTime.of(date, time), ZoneOffset.of("+03:00"))
    val instant = birthday.atTime(19, 0).toInstant(ZoneOffset.of("+09:00"))

    printFormatted(date)
    printFormatted(time)
    printFormatted(dateTime)
    printFormatted(zonedDateTime)
    printFormatted(offsetDateTime)
    printFormatted(instant)

    printFormattedIso(date)
    printFormattedIso(time)
    printFormattedIso(dateTime)
    printFormattedIso(zonedDateTime)
    printFormattedIso(offsetDateTime)
    printFormattedIso(instant)

    LocalDate.of(1960, 5, 1).identifyGeneration()
    LocalDate.of(2005, 5, 1).identifyGeneration()
    LocalDate.of(2013, 12, 30).identifyGeneration()

    // Создай два объекта даты: 25 февраля 2023 года и 25 февраля 2024 года. Создай форматтер, который форматирует дату в месяц и день.
    val date2023 = LocalDate.of(2023, 2, 25)
    val date2024 = LocalDate.of(2024, 2, 25)
    val monthDayFormatter = DateTimeFormatter.ofPattern("MM-dd")

    // Выведи первую отформатированную дату, прибавив к ней 10 дней.
    println(date2023.plus(10, ChronoUnit.DAYS).format(monthDayFormatter))

    // Выведи вторую отформатированную дату, прибавив к ней 10 дней. Найди отличия)))
    println(date2024.plus(10, ChronoUnit.DAYS).format(monthDayFormatter))
    // Отличие: 2024 год високосный, в феврале 29 дней, поэтому 25.02 + 10 дней = 06.03,
    // а в 2023 году в феврале 28 дней, поэтому 25.02 + 10 дней = 07.03.
}

// Создай функцию, которая принимает тип Temporal и выводит форматированное значение в зависимости от того, содержит ли аргумент время и часовой пояс. Temporal - это общий тип для разных классов даты-времени. В форматированном значении нужно выводить часы, минуты, секунды и таймзону, если они представлены в переданном объекте. Обработай в методе все типы дат, которые знаешь. Реализуй два варианта функции - с собственный форматированием и с форматами из ISO коллекции.
fun printFormatted(arg: Temporal) {
    val preparedArg: Temporal = if (arg is Instant) {
        arg.atZone(ZoneId.systemDefault())
    } else {
        arg
    }

    when (preparedArg) {
        is LocalDate -> "dd-MM-yyyy"
        is LocalTime -> "HH:mm:ss"
        is LocalDateTime -> "dd-MM-yyyy HH:mm:ss"
        is ZonedDateTime -> "dd-MM-yyyy HH:mm:ss z"
        is OffsetDateTime -> "dd-MM-yyyy HH:mm:ss ZZZ"
        else -> throw IllegalArgumentException("Неизвестный тип данных")
    }.let {
        DateTimeFormatter.ofPattern(it).format(preparedArg)
    }.also { println(it) }
}

fun printFormattedIso(arg: Temporal) {
    val preparedArg: Temporal = if (arg is Instant) {
        arg.atZone(ZoneId.systemDefault())
    } else {
        arg
    }

    when (preparedArg) {
        is LocalDate -> println(preparedArg)
        is LocalTime -> println(preparedArg)
        is LocalDateTime -> println(preparedArg.format(DateTimeFormatter.ISO_DATE_TIME))
        is ZonedDateTime -> println(preparedArg.format(DateTimeFormatter.ISO_DATE_TIME))
        is OffsetDateTime -> println(preparedArg.format(DateTimeFormatter.ISO_DATE_TIME))
        else -> throw IllegalArgumentException("Неизвестный тип данных")
    }
}

// Создайте функцию identifyGeneration, которая расширяет класс LocalDate и печатает строку, определяющую, к какому поколению принадлежит человек родившийся в эту дату: "Бумер" для тех, кто родился с 1946 по 1964 год включительно, и "Зумер" для тех, кто родился с 1997 по 2012 год включительно. Если дата рождения не попадает ни в один из этих диапазонов, функция должна печатать "Не определено". Для сравнения дат используй методы isAfter(otherDate) и isBefore(otherDate) или проверку вхождения в диапазон. Объекты с эталонными датами вынеси в приватные поля файла с методом identifyGeneration.
fun LocalDate.identifyGeneration() {
    when {
        !isBefore(boomerFrom) && !isAfter(boomerTo) -> println("Бумер")
        !isBefore(zoomerFrom) && !isAfter(zoomerTo) -> println("Зумер")
        else -> println("Не определено")
    }
}