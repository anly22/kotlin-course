package lessons.lesson26.homework

import java.io.File

fun main() {
//Задача 1
//Создайте текстовый файл workspace/task1/example.txt. Запишите в него строку "Hello, Kotlin!", а затем проверьте,
// существует ли файл. Реши задачу с использованием scope функции без создания переменной.
    val workspacePath = System.getProperty("user.dir")
    println(System.getProperty("user.dir")) // /home/anly/Git/kotlin-course
    File("$workspacePath/task1/example.txt").apply{
        parentFile?.mkdirs()
        createNewFile()
        writeText("Hello, Kotlin!")

        if(exists()){
            println("File for Task1 is created")
        }else{
            println("Task1 failed")
        }
    }
// /home/anly/Git/kotlin-course/src/main/kotlin/lessons/lesson26/homework/task1/example.txt

//Задача 2
//Создайте директорию workspace/task2/testDir. Проверьте, является ли она директорией, и выведите её абсолютный путь.
    File("$workspacePath/task2/testDir").apply {
        mkdirs()

        println("Is directory: $isDirectory")
        println("Absolute path: $absolutePath")
    }

//Задача 3
//Создайте директорию workspace/task3/structure. Внутри директории structure создайте папку myDir
// с двумя вложенными поддиректориями subDir1 и subDir2. Проверьте, что myDir действительно содержит эти поддиректории.
// Используй scope функции для минимизации создания переменных а так же метод file.resolve("myDir")
// для создания нового объекта File путём добавления к существующему пути ещё одной секции. И так же для других директорий.
File("$workspacePath/task3/structure").apply {
    resolve("myDir").apply {
        mkdirs()

        resolve("subDir1").mkdirs()
        resolve("subDir2").mkdirs()

        println("myDir contains:")
        listFiles()?.forEach {
            println("${it.name} | Is directory: ${it.isDirectory}")
        }
    }
}

//Задача 4
//Создайте директорию workspace/task4/temp. Внутри директории temp создайте несколько вложенных файлов и директорий.
// Удалите директорию workspace/task4 со всем содержимым
   File("$workspacePath/task4").apply {
        resolve("temp").apply {
            mkdirs()
            resolve("tempDir1").mkdirs()
            resolve("tempDir2").apply {
                mkdirs()
                resolve("tempFile.txt").createNewFile()
            }
            resolve("tempFile.txt").writeText("Temporary file")
        }
        println("Before deletion:")
        listFiles()?.forEach {
            println(it.name)
        }

        println("Deleted: ${deleteRecursively()}")
        println("Does task4 exist? ${exists()}")
    }


//Задача 5
//Создайте файл workspace/task5/config/config.txt. запишите в него список параметров (в формате ключ=значение),
// а затем прочитайте файл и выведите только значения.
    File("$workspacePath/task5/config/config.txt").apply {
        parentFile.mkdirs()
        writeText(
            """
            host=localhost
            port=3306
            database=world
            username=admin
            """.trimIndent()
        )

        println("Values:")
        readLines().forEach {
            println(it.substringAfter("="))
        }
    }

//Задача 6
//Пройди по всем вложенным директориям workspace и выведи в консоль сначала пути директорий, а потом пути файлов
    File(workspacePath).apply {

        println("DIRECTORIES:")
        walkTopDown()
            .filter { it.isDirectory }
            .forEach { println(it.absolutePath) }

        println("\nFILES:")
        walkTopDown()
            .filter { it.isFile }
            .forEach { println(it.absolutePath) }
    }

//Задача 7
//Создайте директорию workspace/task7/docs. Проверь, есть ли файл с именем readme.md.
// Если файла нет, создайте его и запишите текст "This is a README file.". Проверьте текст в файле.
    File("$workspacePath/task7/docs").apply {
        mkdirs()

        resolve("readme.md").apply {
            if (!exists()) {
                writeText("This is a README file.")
                println("README file created")
            } else {
                println("README file already exists")
            }

            println("File content: ${readText()}")
        }
    }

//Задача 8
//Создайте файлы
//workspace/task8/data/1/4/prod/data14.mysql
//workspace/task8/data/2/3/prod/data23.mysql
//workspace/task8/data/5/2/prod/data52.mysql
//Создайте директорию workspace/task8/backup и скопируйте туда файлы из workspace/task8/data сохраняя структуру директорий.
//Для копирования используй метод copyTo. Для получения относительного пути начиная от data используй relativeTo
// от пути до файла, передавая в него путь до базовой директории (то-есть data).
// Полученный relative фрагмент можно присоединить к пути бэкапа через resolve и таким образом
//получить путь назначения копирования, например workspace/task8/backup/1/4/prod/data14.mysql сохраняя весь относительный путь.
    File("$workspacePath/task8/data").apply {
        listOf(
            "1/4/prod/data14.mysql",
            "2/3/prod/data23.mysql",
            "5/2/prod/data52.mysql"
        ).forEach { path ->
            resolve(path).apply {
                parentFile.mkdirs()
                writeText("Database file: $name")
            }
        }

        walkTopDown()
            .filter { it.isFile }
            .forEach { sourceFile ->
                resolve(sourceFile.relativeTo(this).path)
                File("$workspacePath/task8/backup")
                    .resolve(sourceFile.relativeTo(this).path)
                    .apply {
                        parentFile.mkdirs()
                        sourceFile.copyTo(this, overwrite = true)
                    }
            }
    }

    println("Backup files:")

    File("$workspacePath/task8/backup")
        .walkTopDown()
        .filter { it.isFile }
        .forEach { println(it.absolutePath) }
}
