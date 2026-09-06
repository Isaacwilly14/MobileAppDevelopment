

//fun main() {
//    val a = 5
//    val b = 0
//
//    try {
//        println(a / b)
//    } catch (e: ArithmeticException) {
//        println("You can't divide by zero: ${e.message}")
//    } finally {
//        println("Divide by zero")
//    }
//
//}

//==============================Try and Catch as Expression
//fun main() {
//    val a = 5
//    val b = 0
//
//    val result = try {
//        println(a / b)
//    } catch (e: ArithmeticException) {
//        println("You can't divide by zero: ${e.message}")
//        0
//    } finally {
//        println("Divide by zero")
//    }
//
//    println(result)
//
//}

//=======================================LAMBDA EXPRESSIONS===========================================================
//
//fun main() {
//    add(5, 10)
//
//}
//
//fun add(a: Int, b: Int) {
//    println("a + b = ${a + b}")
//}
//==Using Lambda

//fun main(args: Array<String>) {
//
//    val mylambda = {a: Int, b: Int -> println("a + b = ${a+b}")}
//
//    mylambda(8, 9)
//}
//
//fun mylambda(a: Int, b: Int) {
//    println("a + b = ${a+b}")
//}

//Another way to write Lambda using action

//fun main(args: Array<String>) {
//
//    add(5, 10){a: Int -> println(a)}
//
//}
//
//fun add(a: Int, b: Int, action: (Int) -> Unit) {
//    action(a + b)
//}

//================================

//fun main(args: Array<String>) {
//
//    upperCase("hello",{s: String, -> s.uppercase()})
//}
//
//fun upperCase(str: String, myFunction: (String) -> String){
//    val upperCaseWord = myFunction(str)
//
//    println(upperCaseWord)
//}

//===========You can use it

//fun main(args: Array<String>) {
//
//    upperCase("hello") {it.uppercase() }
//}
//
//fun upperCase(str: String, myFunction: (String) -> String){
//    val upperCaseWord = myFunction(str)
//
//    println(upperCaseWord)
//}

//=========================================SCOFF FUNCTIONS=======================================================
//fun main() {
//    val user = User()
//
//
// val result =   with(user) {
//        firstName = "Isaac"
//        lastName = "Tumusiime"
//        age = 31
//        "text"
//    }
//
//}
//
//class User() {
//    var firstName = ""
//    var lastName = ""
//    var age = -1
//}

//======================Episcopal Function
//fun main() {
//    val user = User().apply {
//        firstName = "Isaac"
//        lastName = "Tumusiime"
//        age = 31
//
//    }
//
//    with(user) {
//        println(firstName)
//        println(lastName)
//        println(age)
//    }
//
//}
//
//class User() {
//    var firstName = ""
//    var lastName = ""
//    var age = -1
//}

//===================With score function

//fun main() {
//    val user = User("Isaac", "Tumusiime", 31)
//
//    println(user)
//
//}
//
//data class User(val firstName: String, val lastName: String, val age: Int)

//================Concise way.

//fun main() {
//    val user = User("Isaac", "Tumusiime", 31).also {
//        println(it)
//    }
//}
//
//data class User(val firstName: String, val lastName: String, val age: Int)

//=================Lets core function

//fun main() {
//    val user = User("Isaac", "Tumusiime", 31).also {
//        println(it)
//    }
//}
//
//data class User(val firstName: String, val lastName: String, val age: Int)

//============================
//fun main() {
//
//    var text: String? = null
//    text = "Name"
//    text?.let {
//        println(it)
//    }
//}
//
//data class User(val firstName: String, val lastName: String, val age: Int)

//===============================================THREADS===============================================================
//import kotlin.concurrent.thread
//
//fun main(args: Array<String>) {
//    println("Hello world! 1")
//    println("Hello world! 2")
//    println("Hello world! 3")
//    println("Hello world! 4")
//    println("Hello world! 5")
//    thread {
//        Thread.sleep(5000)
//        println("Thread 2 has finished")
//
//    }
//    println("Hello world! 6")
//    println("Hello world! 7")
//    println("Hello world! 8")
//    println("Hello world! 9")
//    println("Hello world! 10")
//    println("Hello world! 11")
//}

//====================COROUTINES=============


