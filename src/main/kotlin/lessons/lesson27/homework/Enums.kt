package lessons.lesson27.homework

//Задание 1
//Создай Enum со статусами прохождения теста (passed, broken, failed).
enum class TestStatus{
    PASSED,
    BROKEN,
    FAILED
}

//Создай Enum с типами жилой недвижимости для сайта аренды, включая человекопонятные названия этих типов.
enum class PropertyType(val displayName: String) {
    APARTMENT("Квартира"),
    HOUSE("Дом"),
    STUDIO("Студия"),
    TOWNHOUSE("Таунхаус"),
    VILLA("Вилла"),
    PENTHOUSE("Пентхаус")
}

//Создай Enum с планетами солнечной системы, включая расстояние до солнца в астрономических единицах и вес планеты.
enum class Planet(val distanceAu: Double, val massKg: Double) {
    MERCURY(0.39, 3.3011e23),
    VENUS(0.72, 4.8675e24),
    EARTH(1.00, 5.9724e24),
    MARS(1.52, 6.4171e23),
    JUPITER(5.20, 1.8982e27),
    SATURN(9.58, 5.6834e26),
    URANUS(19.2, 8.6810e25),
    NEPTUNE(30.05, 1.02413e26)
}

//Задание 2
//Создай функцию, которая выводит на печать человекочитаемые названия типов недвижимости в порядке возрастания длины названия enum.
fun printPropertyTypes() {
    PropertyType.values()
        .sortedBy { it.name.length }
        .forEach {
            println("${it.name} — ${it.displayName}")
        }
}

//Задание 3
//Создай функцию, которая принимает лямбду без аргументов и возвращаемого значения и возвращает Enum
// со статусом прохождения теста в зависимости от того как выполнится принятая лямбда:
//если без исключений - PASSED
//если будет AssertionError - FAILED
//прочие исключения  - BROKEN
fun testRunner(test: () -> Unit): TestStatus {
    return try {
        test()
        TestStatus.PASSED
    } catch (e: AssertionError) {
        TestStatus.FAILED
    } catch (e: Exception) {
        TestStatus.BROKEN
    }
}

//Задание 4
//Создай функцию, которая принимает лямбду и возвращает enum планеты. Лямбда должна принимать планету и возвращать булево значение.
// Лямбда здесь выступает в качестве фильтра, который должен отфильтровать список всех планет по какому-либо признаку (расстояние или вес).
// Вернуть нужно первый элемент из отфильтрованного списка или выкинуть исключение если список пустой.
fun findPlanet(filter: (Planet) -> Boolean): Planet {
    return Planet.values()
        .firstOrNull { filter(it) }
        ?: throw NoSuchElementException("No planet found")
}