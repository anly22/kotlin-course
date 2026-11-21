package lessons.lesson22.homework

//Воспроизвести фрагменты кода, которые могут привести к возникновению исключений:

fun main() {
    val arg1: String? = null
    println(arg1!!.length) // 1. NullPointerException

    val arg2 = listOf(10, 20, 30)
    println(arg2[5]) // 2. IndexOutOfBoundsException

    val arg3: Any = "Hello"
    val number1 = arg3 as Int // 3. ClassCastException

    setAge(-5) // 4. IllegalArgumentException

    val number2 = "Kotlin".toInt() //5. NumberFormatException

    check(false) {
        "Операция невозможна в текущем состоянии"
    } // 6. IllegalStateException

    val list = mutableListOf<ByteArray>()
    while (true) {
        list.add(ByteArray(1024 * 1024))
    } // 7. OutOfMemoryError

    recursiveFunction() // 8. StackOverflowError

    //Задание 9. Оберни все вызовы из предыдущего задания в блок try-catch и создай для каждого типа ошибки свой catch блок
    // 1. NullPointerException
    try {
        val name: String? = null
        println(name!!.length)
    } catch (e: NullPointerException) {
        println("Перехвачено: NullPointerException")
    }

    // 2. IndexOutOfBoundsException
    try {
        val numbers = listOf(10, 20, 30)
        println(numbers[5])
    } catch (e: IndexOutOfBoundsException) {
        println("Перехвачено: IndexOutOfBoundsException")
    }

    // 3. ClassCastException
    try {
        val value: Any = "Hello"
        val number = value as Int
    } catch (e: ClassCastException) {
        println("Перехвачено: ClassCastException")
    }

    // 4. IllegalArgumentException
    try {
        require(-5 >= 0) {
            "Недопустимый аргумент"
        }
    } catch (e: IllegalArgumentException) {
        println("Перехвачено: IllegalArgumentException")
    }

    // 5. NumberFormatException
    try {
        val number = "Kotlin".toInt()
    } catch (e: NumberFormatException) {
        println("Перехвачено: NumberFormatException")
    }

    // 6. IllegalStateException
    try {
        check(false) {
            "Недопустимое состояние"
        }
    } catch (e: IllegalStateException) {
        println("Перехвачено: IllegalStateException")
    }

    // 7. OutOfMemoryError
    try {
        val list = mutableListOf<ByteArray>()
        while (true) {
            list.add(ByteArray(1024 * 1024))
        }
    } catch (e: OutOfMemoryError) {
        println("Перехвачено: OutOfMemoryError")
    }

    // 8. StackOverflowError
    try {
        fun recursion(): Unit = recursion()
        recursion()
    } catch (e: StackOverflowError) {
        println("Перехвачено: StackOverflowError")
    }

    // for 10:
    analyzeArgument(null) // 1. NullPointerException
    analyzeArgument(emptyList<Any>()) // 2. IndexOutOfBoundsException
    analyzeArgument(listOf(123, 10, "100", true)) // 3. ClassCastException
    analyzeArgument(listOf("Hello", -5, "100", true)) // 4. IllegalArgumentException
    analyzeArgument(listOf("Hello", 5, "Kotlin", true)) // 5. NumberFormatException
    analyzeArgument(listOf("Hello", 5, "100", false)) // 6. IllegalStateException
    analyzeArgument(listOf("Hello", 5, "100", true)) // Исключений не будет

    // for 11
    throw MyAssertionError("Это моё собственное исключение!")

    // for 12
    try {
        val numbers = listOf(10, 20, 30)
        println(numbers[5])
    } catch (e: IndexOutOfBoundsException) {
        println("Перехвачено исключение: ${e::class.simpleName}")
        throw MyIndexException(e)
    }
}

fun setAge(age: Int) {
    require(age >= 0) {
        "Возраст не может быть отрицательным"
    }
}

fun recursiveFunction() {
    recursiveFunction()
}

//Задание 10. Напиши функцию, которая принимает nullable аргумент типа Any и в блоке try/catch выполни набор действий
// с этим аргументом которые могут потенциально вызвать одно из исключений в этом же порядке:
//NullPointerException
//IndexOutOfBoundsException
//ClassCastException
//IllegalArgumentException
//NumberFormatException
//IllegalStateException
//В блоке catch перехватывай исключение с общим типом Throwable а внутри через when определи тип исключения
// и выведи сообщение с названием исключения. Сразу после when выброси перехваченное исключение через throw,
// чтобы прекратить работу программы. Если аргумент функции не вызвал исключение, то выведи текст,
// сообщающий что переданный аргумент фантастически хорош!

fun analyzeArgument(value: Any?) {
    try {
        // 1. NullPointerException
        value!!

        // 2. IndexOutOfBoundsException
        val list = value as? List<*> ?: emptyList<Any?>()
        list[0]

        // 3. ClassCastException
        val string = list[0] as String

        // 4. IllegalArgumentException
        require((list.getOrNull(1) as? Int ?: -1) >= 0) {
            "Число не может быть отрицательным"
        }

        // 5. NumberFormatException
        val number = (list.getOrNull(2) as? String ?: "").toInt()

        // 6. IllegalStateException
        check(list.getOrNull(3) == true) {
            "Недопустимое состояние"
        }

        println("Переданный аргумент фантастически хорош!")

    } catch (e: Throwable) {

        when (e) {
            is NullPointerException ->
                println("Возникло NullPointerException")

            is IndexOutOfBoundsException ->
                println("Возникло IndexOutOfBoundsException")

            is ClassCastException ->
                println("Возникло ClassCastException")

            is IllegalArgumentException ->
                println("Возникло IllegalArgumentException")

            is NumberFormatException ->
                println("Возникло NumberFormatException")

            is IllegalStateException ->
                println("Возникло IllegalStateException")

            else ->
                println("Неизвестное исключение: ${e::class.simpleName}")
        }

        throw e
    }
}

//Задание 11. Создай свой тип исключения в отдельном файле, наследуемый от AssertionError и принимающий текст.
// Выброси это исключение в main

class MyAssertionError(message: String) : AssertionError(message)

//Задание 12. Создай свой тип исключения в отдельном файле, наследуемый от RuntimeException и принимающий
// IndexOutOfBoundsException тип в качестве аргумента. Напиши код, который спровоцирует выброс IndexOutOfBoundsException,
// перехвати его с помощью try-catch и в блоке catch выведи сообщение в консоль и сделай выброс своего типа исключения.

class MyIndexException(
    exception: IndexOutOfBoundsException
) : RuntimeException("Произошла ошибка индекса", exception)