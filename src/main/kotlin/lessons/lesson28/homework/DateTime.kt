package lessons.lesson28.homework

import java.time.*
import java.time.MonthDay.*
import java.time.format.DateTimeFormatter
import java.time.MonthDay
import java.time.temporal.Temporal

// Эталонные даты для определения поколения
private val BOOMER_START = LocalDate.of(1946, 1, 1)
private val BOOMER_END = LocalDate.of(1964, 12, 31)

private val ZOOMER_START = LocalDate.of(1997, 1, 1)
private val ZOOMER_END = LocalDate.of(2012, 12, 31)

fun main() {

    // 1. Создай текущую метку времени и выведи её на печать (чтобы ещё раз запомнить название этого класса)
    val currentDateTime = LocalDateTime.now()
    println("1. Текущая дата и время: $currentDateTime")

    // 2. Создай дату своего дня рождения.
    val birthday = LocalDate.of(1990, 6, 14)
    println("\n2. Дата рождения: $birthday")

    // 3. Создай период между датой своего рождения и текущей датой. Выведи на печать количество лет из этого периода.
    val currentDate = LocalDate.now()
    val period = Period.between(birthday, currentDate)
    println("\n3. Возраст: ${period.years} лет")

    // 4. Создай функцию, которая принимает тип Temporal и выводит форматированное значение в зависимости от того,
    // содержит ли аргумент время и часовой пояс. Temporal - это общий тип для разных классов даты-времени.
    // В форматированном значении нужно выводить часы, минуты, секунды и таймзону, если они представлены в переданном объекте.
    // Обработай в методе все типы дат, которые знаешь. Реализуй два варианта функции - с собственный форматированием и с форматами из ISO коллекции.
    // Вариант 1 — собственное форматирование
    fun printTemporalCustom(temporal: Temporal) {
        val formatted = when (temporal) {
            is LocalDate -> temporal.format(
                DateTimeFormatter.ofPattern("dd.MM.yyyy")
            )

            is LocalTime -> temporal.format(
                DateTimeFormatter.ofPattern("HH:mm:ss")
            )

            is LocalDateTime -> temporal.format(
                DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")
            )

            is ZonedDateTime -> temporal.format(
                DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss z")
            )

            is OffsetDateTime -> temporal.format(
                DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss XXX")
            )

            is OffsetTime -> temporal.format(
                DateTimeFormatter.ofPattern("HH:mm:ss XXX")
            )

            is Year -> temporal.toString()

            is YearMonth -> temporal.format(
                DateTimeFormatter.ofPattern("MM.yyyy")
            )

            else -> "Неизвестный тип даты или времени"
        }

        println("${temporal.javaClass.simpleName}: $formatted")
    }

    // Вариант 2 — использование ISO-форматов
    fun printTemporalISO(temporal: Temporal) {
        val formatted = when (temporal) {
            is LocalDate -> temporal.format(DateTimeFormatter.ISO_LOCAL_DATE)

            is LocalTime -> temporal.format(DateTimeFormatter.ISO_LOCAL_TIME)

            is LocalDateTime -> temporal.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)

            is ZonedDateTime -> temporal.format(DateTimeFormatter.ISO_ZONED_DATE_TIME)

            is OffsetDateTime -> temporal.format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)

            is OffsetTime -> temporal.format(DateTimeFormatter.ISO_OFFSET_TIME)

            is Year -> temporal.format(DateTimeFormatter.ofPattern("yyyy"))

            is YearMonth -> temporal.format(DateTimeFormatter.ofPattern("yyyy-MM"))

            else -> "Неизвестный тип даты или времени"
        }

        println("${temporal.javaClass.simpleName}: $formatted")
    }

    // 5. Создай объекты дат и / или времени которые мы изучили и по очереди передай их в метод созданный выше. Не используй в них метод now()
    val dates: List<Temporal> = listOf(
        LocalDate.of(2024, 6, 15),
        LocalTime.of(14, 30, 45),
        LocalDateTime.of(2024, 6, 15, 14, 30, 45),
        ZonedDateTime.of(2024, 6, 15, 14, 30, 45, 0,
            ZoneId.of("Europe/Kyiv")),
        OffsetDateTime.of(2024, 6, 15, 14, 30, 45, 0,
            ZoneOffset.ofHours(3)),
        OffsetTime.of(
            LocalTime.of(14, 30, 45),
            ZoneOffset.ofHours(3)
        ),
        Year.of(2024),
        YearMonth.of(2024, 6),
        of(6, 15)
    ) as List<Temporal>

    println("\n5. Собственное форматирование:")
    dates.forEach { printTemporalCustom(it) }

    println("\n5. Форматирование ISO:")
    dates.forEach { printTemporalISO(it) }

    // 6. Создайте функцию identifyGeneration, которая расширяет класс LocalDate и печатает строку, определяющую, к какому поколению
    // принадлежит человек родившийся в эту дату: "Бумер" для тех, кто родился с 1946 по 1964 год включительно, и "Зумер"
    // для тех, кто родился с 1997 по 2012 год включительно. Если дата рождения не попадает ни в один из этих диапазонов,
    // функция должна печатать "Не определено". Для сравнения дат используй методы isAfter(otherDate) и isBefore(otherDate)
    // или проверку вхождения в диапазон. Объекты с эталонными датами вынеси в приватные поля файла с методом identifyGeneration.
    fun LocalDate.identifyGeneration() {
        val generation = when {
            !this.isBefore(BOOMER_START) && !this.isAfter(BOOMER_END) ->
                "Бумер"

            !this.isBefore(ZOOMER_START) && !this.isAfter(ZOOMER_END) ->
                "Зумер"

            else -> "Не определено"
        }

        println("$this — $generation")
    }

    println("\n6. Определение поколения:")
    LocalDate.of(1955, 3, 10).identifyGeneration()
    LocalDate.of(2005, 7, 20).identifyGeneration()
    LocalDate.of(1980, 1, 1).identifyGeneration()

    // 7. Создай два объекта даты: 25 февраля 2023 года и 25 февраля 2024 года. Создай форматтер, который форматирует дату в месяц и день.
    val date2023 = LocalDate.of(2023, 2, 25)
    val date2024 = LocalDate.of(2024, 2, 25)

    val formatter = DateTimeFormatter.ofPattern("MMMM dd")

    // 8. Выведи первую отформатированную дату, прибавив к ней 10 дней.
    val result2023 = date2023.plusDays(10)
    println("\n8. 2023 год: ${result2023.format(formatter)}")

    // 9. Выведи вторую отформатированную дату, прибавив к ней 10 дней. Найди отличия)))
    val result2024 = date2024.plusDays(10)
    println("9. 2024 год: ${result2024.format(formatter)}")
}
