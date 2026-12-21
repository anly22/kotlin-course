package lessons.lesson29.homework

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import java.io.File

// Задание 1. Enum с должностями сотрудников
enum class CharacterTypes {
    CTO,
    UX_UI,
    CRM,
    FRONTEND_DEV,
    TEAM_LEAD,
    BACKEND_DEV,
    PM,
    SYSADMIN,
    QA
}

// Data class сотрудника
data class Employee(
    val name: String,
    val isEmployed: Boolean,
    val birthDate: String,
    val position: CharacterTypes,
    val subordinates: List<Employee> = emptyList()
)

// Настройка GSON с красивым форматированием JSON
val gson: Gson = GsonBuilder()
    .setPrettyPrinting()
    .create()


// Задание 2. Создание рабочей группы
fun createWorkGroup(): Employee {

    // Frontend Team
    val frontendLead = Employee(
        name = "Anna",
        isEmployed = true,
        birthDate = "1990-05-15",
        position = CharacterTypes.TEAM_LEAD,
        subordinates = listOf(
            Employee(
                name = "Ivan",
                isEmployed = true,
                birthDate = "1995-03-10",
                position = CharacterTypes.FRONTEND_DEV
            ),
            Employee(
                name = "Maria",
                isEmployed = true,
                birthDate = "1998-07-20",
                position = CharacterTypes.FRONTEND_DEV
            ),
            Employee(
                name = "Olga",
                isEmployed = true,
                birthDate = "1997-11-02",
                position = CharacterTypes.UX_UI
            ),
            Employee(
                name = "Alex",
                isEmployed = true,
                birthDate = "1994-09-12",
                position = CharacterTypes.QA
            )
        )
    )

    // Backend Team
    val backendLead = Employee(
        name = "Peter",
        isEmployed = true,
        birthDate = "1988-04-22",
        position = CharacterTypes.TEAM_LEAD,
        subordinates = listOf(
            Employee(
                name = "Dmitry",
                isEmployed = true,
                birthDate = "1992-06-18",
                position = CharacterTypes.BACKEND_DEV
            ),
            Employee(
                name = "Sergey",
                isEmployed = true,
                birthDate = "1996-01-25",
                position = CharacterTypes.BACKEND_DEV
            ),
            Employee(
                name = "Max",
                isEmployed = true,
                birthDate = "1991-12-05",
                position = CharacterTypes.SYSADMIN
            ),
            Employee(
                name = "Elena",
                isEmployed = true,
                birthDate = "1993-08-14",
                position = CharacterTypes.QA
            )
        )
    )

    // Project Manager
    val pm = Employee(
        name = "John",
        isEmployed = true,
        birthDate = "1985-02-11",
        position = CharacterTypes.PM,
        subordinates = listOf(
            frontendLead,
            backendLead
        )
    )

    // Customer Relationship Manager
    val crm = Employee(
        name = "Kate",
        isEmployed = true,
        birthDate = "1991-10-30",
        position = CharacterTypes.CRM
    )

    // CTO — руководитель всей компании
    return Employee(
        name = "Michael",
        isEmployed = true,
        birthDate = "1980-12-01",
        position = CharacterTypes.CTO,
        subordinates = listOf(pm, crm)
    )
}


// Задание 3. Сериализация CTO в JSON и запись в файл
fun saveEmployee(employee: Employee) {

    // Преобразуем объект Employee в JSON
    val employeeJson = gson.toJson(employee)

    // Записываем JSON в файл в корне проекта
    File("employees.json").writeText(employeeJson)

    println("Employee successfully saved to employees.json")
}


// Задание 4. Чтение JSON из файла и десериализация
fun readEmployee(): Employee {

    // Читаем содержимое файла
    val employeeJson = File("employees.json").readText()

    // Преобразуем JSON обратно в объект Employee
    val employee = gson.fromJson(employeeJson, Employee::class.java)

    println("\nDeserialized employee:")
    println(employee)

    return employee
}


// Задание 5. Рекурсивное получение всех сотрудников
fun getAllEmployees(employee: Employee): List<Employee> {

    // Список для хранения сотрудников
    val result = mutableListOf<Employee>()

    // Добавляем текущего сотрудника без вложенного списка подчинённых
    result.add(employee.copy(subordinates = emptyList()))

    // Рекурсивно обходим всех подчинённых
    for (subordinate in employee.subordinates) {
        result.addAll(getAllEmployees(subordinate))
    }

    return result
}


// Группировка сотрудников по должностям
fun printEmployeesByPosition(employee: Employee) {

    // Получаем плоский список всех сотрудников
    val allEmployees = getAllEmployees(employee)

    // Группируем сотрудников по должности
    val groupedEmployees = allEmployees.groupBy { it.position }

    // Выводим должности и имена сотрудников
    groupedEmployees.forEach { (position, employees) ->

        println("\n$position:")

        val names = employees.joinToString(", ") { it.name }

        println(names)
    }
}


// Главная функция
fun main() {

    // Задание 2. Создаём рабочую группу
    val cto = createWorkGroup()

    // Задание 3. Сохраняем CTO и всю структуру компании в файл
    saveEmployee(cto)

    // Задание 4. Читаем файл и восстанавливаем объект Employee
    val restoredEmployee = readEmployee()

    // Задание 5. Группируем всех сотрудников по должностям
    println("\n========== EMPLOYEES BY POSITION ==========")

    printEmployeesByPosition(restoredEmployee)
}
