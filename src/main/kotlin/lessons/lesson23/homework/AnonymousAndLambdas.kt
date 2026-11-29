package lessons.lesson23.homework

/* Создай функцию, которая принимает список чисел и возвращает среднее арифметическое всех чётных чисел этого списка.
 С помощью require проверь, что список не пустой.
Создай аналогичную анонимную функцию.
Создай аналогичное лямбда выражение с указанием типа.
Создай лямбда выражение без указания типа.
Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных (в том числе пустого).*/

fun average1(arg: List<Int>): Double {
    require(arg.isNotEmpty()) { "List shouldn't be empty" }
    val allEven = mutableListOf<Int>()
    arg.forEach {
        if (it % 2 == 0) {
            allEven.add(it)
        }
    }
    require(allEven.isNotEmpty()) { "No evens" }
    return allEven.sum().toDouble() / allEven.size
}

fun average2(arg: List<Int>): Double {
    require(arg.isNotEmpty()) { "List shouldn't be empty" }
    val allEven = arg.filter { it % 2 == 0 }
    require(allEven.isNotEmpty()) { "No evens" }
    return allEven.sum().toDouble() / allEven.size
}

val evenAvg1 = fun(arg: List<Int>): Double {
    require(arg.isNotEmpty()) { "List shouldn't be empty" }
    val allEven = arg.filter { it % 2 == 0 }
    require(allEven.isNotEmpty()) { "No evens" }
    return allEven.sum().toDouble() / allEven.size
}

val evenAvg2: (List<Int>) -> Double = {
    require(it.isNotEmpty()) { "List shouldn't be empty" }
    val allEven = it.filter { it % 2 == 0 }
    require(allEven.isNotEmpty()) { "No evens" }
    allEven.sum().toDouble() / allEven.size
}

val evenAvg3 = { arg: List<Int> ->
    require(arg.isNotEmpty()) { "List shouldn't be empty" }
    val allEven = arg.filter { it % 2 == 0 }
    require(allEven.isNotEmpty()) { "No evens" }
    allEven.sum().toDouble() / allEven.size
}

/* Создай функцию, которая принимает большое число и возвращает сумму цифр этого числа.
 Сделай проверку, что входящее число больше нуля. Подсказка: для парсинга символа в число можно использовать функцию digitToInt()
Создай аналогичную анонимную функцию.
Создай аналогичное лямбда выражение с указанием типа.
Создай лямбда выражение без указания типа.
Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.*/

fun digitsSum(arg: Long): Int {
    require(arg > 0) { "Number should be > 0" }
    val s = arg.toString()
    var sum = 0
    for (i in 0 until s.length) {
        sum += s[i].digitToInt()
    }
    return sum
}

val digitsSum1 = fun(arg: Long): Int{
    require(arg > 0)
    val s = arg.toString()
    var sum = 0
    for (i in s.indices) {
        sum += s[i].digitToInt()
    }
    return sum
}

val digitsSum2: (Long) -> Int = {
    require(it > 0)
    val s = it.toString()
    var sum = 0
    for ( i in s.indices ){
        sum += s[i].digitToInt()
    }
    sum
}

val digitsSum3 = {
    arg: Long ->
    require(arg > 0)
    val s = arg.toString()
    var sum = 0
    for ( i in s.indices ){
        sum += s[i].digitToInt()
    }
    sum
}

/* Создай функцию-расширение списка чисел, которая будет возвращать множество дубликатов чисел
(встречающихся в списке более одного раза).
Создай аналогичную анонимную функцию.
Создай аналогичное лямбда выражение с указанием типа.
Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.*/

fun <T : Number> List<T>.findDuplicates(): Set<T> {
    val seen = mutableSetOf<T>()
    val duplicates = mutableSetOf<T>()
    forEach {
        if (!seen.add(it)) {
            duplicates.add(it)
        }
    }
    return duplicates
}

val findDuplicates1 = fun(numbers: List<Int>): Set<Int> {
    val seen = mutableSetOf<Int>()
    val duplicates = mutableSetOf<Int>()
    numbers.forEach {
        if (!seen.add(it)) {
            duplicates.add(it)
        }
    }
    return duplicates
}

val findDuplicates2: (List<Int>) -> Set<Int> = { numbers ->
    val seen = mutableSetOf<Int>()
    val duplicates = mutableSetOf<Int>()
    numbers.forEach {
        if (!seen.add(it)) {
            duplicates.add(it)
        }
    }
    duplicates
}

fun main() {

    println("========== TASK 1: AVERAGE OF EVEN NUMBERS ==========")

    val test1 = listOf(2, 4, 6, 8)
    val test2 = listOf(1, 2, 3, 4, 5)
    val test3 = listOf(2, 5, 7)
    val test4 = listOf(1, 3, 5, 7)
    val test5 = listOf(2, 3, 4, 5, 8)
    val test6 = emptyList<Int>()

    println("Regular function:")
    println(average2(test1))
    println(average2(test5))

    println("\nAnonymous function:")
    println(evenAvg1(test2))

    println("\nLambda with type:")
    println(evenAvg2(test3))

    println("\nLambda without type:")
    println(evenAvg3(test5))

    println("\nTesting lists without even numbers:")
    try {
        println(average2(test4))
    } catch (e: IllegalArgumentException) {
        println("Caught: ${e::class.simpleName}")
    }

    println("\nTesting empty list:")
    try {
        println(evenAvg3(test6))
    } catch (e: IllegalArgumentException) {
        println("Caught: ${e::class.simpleName}")
    }


    println("\n========== TASK 2: SUM OF DIGITS ==========")

    val number1 = 123L
    val number2 = 987654321L
    val number3 = 1000000000L
    val number4 = 55555L
    val number5 = 9L
    val number6 = 0L
    val number7 = -123L

    println("Regular function:")
    println(digitsSum(number1))
    println(digitsSum(number2))

    println("\nAnonymous function:")
    println(digitsSum1(number3))

    println("\nLambda with type:")
    println(digitsSum2(number4))

    println("\nLambda without type:")
    println(digitsSum3(number5))

    println("\nTesting zero:")
    try {
        println(digitsSum(number6))
    } catch (e: IllegalArgumentException) {
        println("Caught: ${e::class.simpleName}")
    }

    println("\nTesting negative number:")
    try {
        println(digitsSum3(number7))
    } catch (e: IllegalArgumentException) {
        println("Caught: ${e::class.simpleName}")
    }


    println("\n========== TASK 3: FIND DUPLICATES ==========")

    val duplicateTest1 = listOf(1, 2, 3, 2, 4, 5, 3, 3, 6, 1)
    val duplicateTest2 = listOf(10, 10, 10, 10)
    val duplicateTest3 = listOf(1, 2, 3, 4, 5)
    val duplicateTest4 = listOf(5, 5, 2, 2, 1, 1)
    val duplicateTest5 = emptyList<Int>()
    val duplicateTest6 = listOf(-1, -2, -1, 0, 0, 3)

    println("Extension function:")
    println(duplicateTest1.findDuplicates())
    println(duplicateTest2.findDuplicates())
    println(duplicateTest3.findDuplicates())
    println(duplicateTest4.findDuplicates())
    println(duplicateTest5.findDuplicates())
    println(duplicateTest6.findDuplicates())

    println("\nAnonymous function:")
    println(findDuplicates1(duplicateTest1))
    println(findDuplicates1(duplicateTest2))
    println(findDuplicates1(duplicateTest3))

    println("\nLambda with type:")
    println(findDuplicates2(duplicateTest1))
    println(findDuplicates2(duplicateTest2))
    println(findDuplicates2(duplicateTest3))

    println("\nTesting Double values:")
    println(listOf(1.5, 2.5, 1.5, 3.5, 2.5).findDuplicates())


    println("\n========== ALL TESTS COMPLETED ==========")
}
