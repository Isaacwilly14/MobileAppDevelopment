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
fun main() {
    val a = 5
    val b = 0

    val result = try {
        println(a / b)
    } catch (e: ArithmeticException) {
        println("You can't divide by zero: ${e.message}")
        0
    } finally {
        println("Divide by zero")
    }

    println(result)

}

