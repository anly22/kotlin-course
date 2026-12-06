package lessons.lesson24.homework


/*
ЗАДАНИЕ 1
Создай функцию, которая:
1. Принимает булево значение.
2. Принимает функцию, принимающую строку и ничего не возвращающую.
3. Возвращает целое число.
*/

fun task1(
    flag: Boolean,
    action: (String) -> Unit
): Int {
    if (flag) {
        action("Hello Kotlin")
    }

    return 42
}

/*
ЗАДАНИЕ 2
Создай функцию-расширение целого числа, которая:
1. Принимает функцию-расширение целого числа,
   принимающую строку и возвращающую список строк.
2. Возвращает список строк.
*/

fun Int.task2(
    action: Int.(String) -> List<String>
): List<String> {
    return this.action("Hello")
}

/*
ЗАДАНИЕ 3
Создай функцию с двумя дженериками, расширяющую первый
дженерик, которая:
1. Принимает функцию, расширяющую первый дженерик,
   ничего не принимающую и возвращающую второй дженерик.
2. Возвращает второй дженерик.
*/

fun <T, R> T.task3(
    action: T.() -> R
): R {
    return this.action()
}

/*
ЗАДАНИЕ 4
Создай функцию, которая:
1. Принимает строку.
2. Возвращает функцию, которая ничего не принимает
   и возвращает строку.
*/

fun task4(value: String): () -> String {
    return {
        value.uppercase()
    }
}

/*
ЗАДАНИЕ 5
Создай функцию-расширение дженерика, которая:
1. Ничего не принимает.
2. Возвращает функцию, принимающую строку
   и возвращающую дженерик.
*/

fun <T> T.task5(): (String) -> T {
    return {
        this
    }
}

/*
ЗАДАНИЕ 6
Скопируй набор кодов цвета и функцию окрашивания строки в переданный цвет из набора.
*/

object Colors {
    const val RESET = "\u001B[0m"
    const val RED = "\u001B[31m"
    const val GREEN = "\u001B[32m"
    const val YELLOW = "\u001B[33m"
    const val BLUE = "\u001B[34m"
    const val PURPLE = "\u001B[35m"
    const val CYAN = "\u001B[36m"
    const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
    return "$color$this${Colors.RESET}"
}

/*
ЗАДАНИЕ 6.1
Напиши функцию colorizeWords, которая:
1. Расширяет String.
2. Принимает функцию, которая получает слово и возвращает это же слово, но окрашенное.
3. Разбивает исходную строку на слова по пробелу.
4. Обрабатывает каждое слово переданной функцией.
*/

fun String.colorizeWords(
    action: (String) -> String
) {
    this.split(" ").filter { it.isNotEmpty() }.forEach {
        print("${action(it)} ")
    }

    println()
}

/*
ЗАДАНИЕ 6.2
Цвет слова зависит от его характеристик:

- начинается с большой буквы;
- длина меньше трёх символов;
- длина больше шести символов;
- длина кратна двум;
- все прочие слова получают отдельный цвет.
*/

fun colorByCharacteristics(word: String): String {

    val color = when {
        word.firstOrNull()?.isUpperCase() == true -> Colors.RED
        word.length < 3 -> Colors.GREEN
        word.length > 6 -> Colors.BLUE
        word.length % 2 == 0 -> Colors.YELLOW
        else -> Colors.PURPLE
    }

    return word.colorize(color)
}

/*
ЗАДАНИЕ 6.3
Цвет слова выбирается по очереди из списка цветов через счётчик.
Когда счётчик доходит до конца списка, он обнуляется и начинается заново.
*/

fun createCyclicColorizer(): (String) -> String {

    val colors = listOf(
        Colors.RED,
        Colors.GREEN,
        Colors.BLUE,
        Colors.YELLOW,
        Colors.PURPLE,
        Colors.CYAN
    )

    var counter = 0

    return { word ->
        val color = colors[counter]

        counter = (counter + 1) % colors.size

        word.colorize(color)
    }
}

/*
ЗАДАНИЕ 6.4
Цвет слова выбирается по очереди из списка цветов через счётчик.
Счётчиком управляет функция, хранящаяся в изменяемой переменной.
Сначала функция увеличивает счётчик.
На последнем индексе заменяется на функцию уменьшения.
На нулевом индексе снова заменяется на функцию увеличения.
*/
//
//fun createPingPongColorizer(): (String) -> String {
//
//}


fun main() {
    println("========== TASK 1 ==========")
    val result1 = task1(true) {
        println("Received string: $it")
    }
    println("Returned integer: $result1")

    println("\n========== TASK 2 ==========")
    val result2 = 10.task2 { text ->
        listOf(
            "$this",
            text,
            "$this $text"
        )
    }
    println(result2)

    println("\n========== TASK 3 ==========")
    val result3 = "Kotlin".task3 {
        this.length
    }
    println(result3)

    println("\n========== TASK 4 ==========")
    val action4 = task4("Kotlin")
    println(action4())

    println("\n========== TASK 5 ==========")
    val action5 = 100.task5()
    println(action5("Hello"))
    val anotherAction5 = "Kotlin".task5()
    println(anotherAction5("World"))

    println("\n========== TASK 6 ==========")
    val text = """
        Higher order functions allow functions to accept other functions
        as parameters and return functions as results. Kotlin supports
        lambda expressions anonymous functions and function references.
        Functions can also be used as variables and passed to other functions.
    """.trimIndent()


    // 6.2 Цвет в зависимости от характеристик слова
    println("\n--- Color by characteristics ---")
    text.colorizeWords(::colorByCharacteristics)


    // 6.3 Циклическое переключение цветов
    println("\n--- Cyclic colors ---")
    val cyclicColorizer = createCyclicColorizer()
    text.colorizeWords(cyclicColorizer)
    }
