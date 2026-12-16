open class Person(var name: String, var address: String) {
    override fun toString(): String {
        return "$name($address)"
    }
}

class Student(name: String, address: String) : Person(name, address) {
    var numCourses = 0
    val courses = mutableListOf<String>()
    val grades = mutableListOf<Int>()

    fun addCourseGrade(course: String, grade: Int) {
        courses.add(course)
        grades.add(grade)
        numCourses++
    }

    fun printGrades() {
        for (i in courses.indices) {
            println("${courses[i]}: ${grades[i]}")
        }
    }

    fun getAverageGrades(): Double {
        if (numCourses == 0)
            return 0.0

        return grades.average()
    }

    override fun toString(): String {
        return "Student: $name($address)"
    }
}

class Teacher(name: String, address: String) : Person(name, address) {
    var numCourses = 0
    val courses = mutableListOf<String>()

    fun addCourse(course: String): Boolean {
        if (course in courses) return false

        courses.add(course)
        numCourses++
        return true
    }

    fun removeCourse(course: String): Boolean {
        if (course !in courses) return false

        courses.remove(course)
        numCourses--
        return true
    }

    override fun toString(): String {
        return "Teacher: $name($address)"
    }
}

fun main() {
    val student = Student("Ahmed", "Cairo")
    println(student)
    student.addCourseGrade("Math", 90)
    student.addCourseGrade("English", 85)
    student.printGrades()
    println("Average: ${student.getAverageGrades()}")

    val teacher = Teacher("Sara", "Giza")
    println(teacher)
    teacher.addCourse("Math")
    println(teacher.courses)
}
