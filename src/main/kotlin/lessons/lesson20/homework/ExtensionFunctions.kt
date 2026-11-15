package lessons.lesson20.homework

import kotlin.math.absoluteValue

/*
1. Определите функцию-расширение для массива чисел, которая не принимает аргументов и возвращает пару из чисел - первое и последнее.
Если массив был пуст то вернуть пару из null значений.
 */

fun Array<Int>.firstAndLast(): Pair<Int?, Int?> {
    return if (isEmpty()) {
        null to null
    } else {
        first() to last()
    }
}

/*
2. Создайте функцию-расширение для изменяемого списка элементов:
1. с дженериком T ограниченным интерфейсом Comparable<T>
2. которая принимает булево значение
3. возвращает этот же список только в виде неизменяемого
4. сам изменяемый список при этом должен стать отсортированным по возрастанию, если в функцию передано true и по убыванию,
 если false (используем функции sort() и sortDescending()
 */

fun <T : Comparable<T>> MutableList<T>.sortAndReturn(isAscending: Boolean): List<T> {
    if (isAscending) {
        sort()
    } else {
        sortDescending()
    }

    return toList()
}

/*
3. Создайте функцию-расширение для nullable словаря с дженериком:
1. Ключ является дженериком
2. Значение является списком из дженериков
3. Принимает целое число
4. Возвращает nullable словарь из ключей изначального словаря приведённых к строке через toString()
5. Значений из nullable дженерика, взятых из изначального ключа-списка по индексу из аргумента,
 если такого индекса нет - значением будет null
 */

fun <K, T> Map<K, List<T?>?>?.getByIndex(index: Int): Map<String, T?>? {
    return this?.map { (key, value) ->
        key.toString() to value?.getOrNull(index)
    }?.toMap()
}

/*
4. Реализуйте метод расширения within для класса Number, который проверяет, что текущее число отклоняется от эталонного
не более допустимого значения. Метод принимает два параметра: other — число для сравнения и deviation — максимально допустимое
отклонение. Метод должен возвращать true, если разница между текущим числом и числом для сравнения не превышает
заданное отклонение. Протестируйте функцию на разных типах чисел.
Для получения отклонения, у разницы чисел нужно вызвать свойство absoluteValue.
 */

fun Number.within(other: Number, deviation: Number): Boolean {
    return (toDouble() - other.toDouble()).absoluteValue <= deviation.toDouble()
}

/*
5. Реализуйте для класса String два метода расширения: encrypt и decrypt.
Метод encrypt должен сдвигать каждый символ исходной строки на заданное число позиций вперед по таблице Unicode,
а метод decrypt — на то же число позиций назад. Оба метода принимают один параметр base типа Int,
который определяет величину сдвига. Протестируйте вашу реализацию, убедившись,
что после шифрования и последующей расшифровки строка возвращается к исходному состоянию.
Сдвиг по таблице Unicode реализуется простым прибавлением или вычитанием размера сдвига к char символу.
 */

fun String.encrypt(base: Int): String {
    return map { it + base }.joinToString("")
}

fun String.decrypt(base: Int): String {
    return map { it - base }.joinToString("")
}

/*
6. Многие уже знают любимую игру в Твиттере - собирание разных слов из букв через ответы (но мы то знаем что слово
только одно, но не будем его называть). Напиши метод расширения строки, который будет принимать список имён пользователей
и выводить в консоли исходную строку побуквенно в верхнем регистре в столбик: имя автора и букву под ним.
 */

fun String.printLetters(users: List<String>) {
    uppercase().forEachIndexed { index, letter ->
        println("${users.getOrNull(index)}")
        println(letter)
    }
}

fun main(){
    println(arrayOf(10, 20, 30, 40).firstAndLast()) // (10, 40)
    println(emptyArray<Int>().firstAndLast()) // (null, null)

    println(mutableListOf(5, 2, 8, 1).sortAndReturn(true))

    val data: Map<Int, List<String?>?>? = mapOf(
        1 to listOf("one", "two", "three"),
        2 to listOf("four", null, "six"),
        3 to null
    )
    println(data.getByIndex(1)) // {1=two, 2=null, 3=null}
    println(data.getByIndex(5)) // {1=null, 2=null, 3=null}
    val nullMap: Map<Int, List<String?>?>? = null
    println(nullMap.getByIndex(1))

    println(10.within(12, 2))          // true
    println(10.within(15, 3))           // false
    println(10.5.within(10, 0.5))       // true
    println(10.5f.within(11, 1))        // true
    println(100L.within(90, 10))         // true

    val original = "Hello Kotlin"
    val encrypted = original.encrypt(3)
    val decrypted = encrypted.decrypt(3)

    println(encrypted)
    println(decrypted)
    println(original == decrypted) // true

    "cat".printLetters(
        listOf("Alice", "Bob", "Charlie")
    )
}
