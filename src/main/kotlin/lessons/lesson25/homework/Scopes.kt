package lessons.lesson25.homework

/* Задание 1. Функция высшего порядка: измерение времени выполнения
Создайте функцию timeTracker, которая принимает другую функцию в качестве аргумента и измеряет время её выполнения.
Функция timeTracker должна возвращать затраченное время в миллисекундах.
Для измерения времени используйте System.currentTimeMillis() до и после выполнения переданной функции.
Для проверки результата можно выполнить в ней например такой ресурсоёмкий код:

val myFunction = {
   val list = List(10000000) { (0..10000).random() }
   list.sorted()
}
 */

fun timeTracker(action: () -> Any?): Long {
    val startTime = System.currentTimeMillis()
    action()
    val endTime = System.currentTimeMillis()

    return endTime - startTime
}

/*
Давайте создадим два класса, которые будут использоваться в заданиях для демонстрации работы scope функций с преобразованием объектов и инициализацией или обновлением полей. Классы будут представлять собой Person и Employee, где Employee может быть создан на основе данных класса Person.
Классы для выполнения заданий
 */

class Person(val name: String, val age: Int) {
    var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
    var email: String = ""
    var department: String = "General"
}

/* Задание 2. Использование apply для инициализации Employee
Создайте объект Employee и используйте apply для инициализации его полей email и department.
 */

fun task2(): Employee {
    return Employee("Anna", 30, "QA Engineer").apply {
        email = "anna@example.com"
        department = "Testing"
    }
}

/* Задание 3. Использование also для логирования
Создайте функцию, принимающую объект Person и выводящую информацию об объекте в консоль в красивом, отформатированном виде.
Используй with для создания контекста Person и возможности использовать поля объекта напрямую без обращения к переменной.

Создайте объект Person и используйте also для добавления почты и печати данных в консоль с помощью метода который только что создали.
 */

fun printPerson(person: Person) {
    with(person) {
        println("========== PERSON ==========")
        println("Name: $name")
        println("Age: $age")
        println("Email: $email")
        println("============================")
    }
}

fun task3(): Person {
    return Person("Anna", 30).also {
        it.email = "anna@example.com"
        printPerson(it)
    }
}

/* Задание 4. Использование with для преобразования Person в Employee
Создайте объект класса Person. Используйте функцию with, чтобы создать из этого объекта Employee, указав дополнительно должность.
Возвращаемым значением должен быть новый объект Employee.
 */

fun task4(): Employee {
    val person = Person("Anna", 30).apply {
        email = "anna@example.com"
    }

    return with(person) {
        Employee(name, age, "QA Engineer").apply {
            email = this@with.email
        }
    }
}


/* Задание 5. Использование run для преобразования Person в Employee
Перепиши предыдущую задачу на использование run вместо with.
 */

fun task5(): Employee {
    val person = Person("Anna", 30).apply {
        email = "anna@example.com"
    }

    return person.run {
        Employee(name, age, "QA Engineer").apply {
            email = this@run.email
        }
    }
}

/* Задание 6. Использование let для безопасного преобразования Person в Employee
Создайте функцию toEmployee, которая расширяет класс Person, который может быть null. В функции используйте функцию let
для создания Employee, только если объект Person не null. В противном случае возвращается null
 */

fun Person?.toEmployee(position: String): Employee? {
    return this?.let {
        Employee(it.name, it.age, position).apply {
            email = it.email
        }
    }
}

fun main() {

    // Задание 1
    println("===== TASK 1 =====")

    val myFunction = {
        val list = List(10_000_000) { (0..10_000).random() }
        list.sorted()
    }

    val executionTime = timeTracker(myFunction)
    println("Execution time: $executionTime ms")


    // Задание 2
    println("\n===== TASK 2 =====")

    val employee2 = task2()

    println("Name: ${employee2.name}")
    println("Position: ${employee2.position}")
    println("Email: ${employee2.email}")
    println("Department: ${employee2.department}")


    // Задание 3
    println("\n===== TASK 3 =====")

    val person3 = task3()


    // Задание 4
    println("\n===== TASK 4 =====")

    val employee4 = task4()

    println("Name: ${employee4.name}")
    println("Age: ${employee4.age}")
    println("Position: ${employee4.position}")
    println("Email: ${employee4.email}")


    // Задание 5
    println("\n===== TASK 5 =====")

    val employee5 = task5()

    println("Name: ${employee5.name}")
    println("Age: ${employee5.age}")
    println("Position: ${employee5.position}")
    println("Email: ${employee5.email}")


    // Задание 6
    println("\n===== TASK 6 =====")

    val person6: Person? = Person("Anna", 30).apply {
        email = "anna@example.com"
    }

    val employee6 = person6.toEmployee("Automation QA")

    println("Name: ${employee6?.name}")
    println("Age: ${employee6?.age}")
    println("Position: ${employee6?.position}")
    println("Email: ${employee6?.email}")

    // Проверяем случай, когда Person == null
    val emptyPerson: Person? = null
    val emptyEmployee = emptyPerson.toEmployee("Developer")

    println("Employee from null Person: $emptyEmployee")
}
