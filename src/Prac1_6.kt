fun add(a: Int, b: Int) {
    println("Addition = " + (a + b))
}

fun subtract(a: Int, b: Int) {
    println("Subtraction = " + (a - b))
}

fun multiply(a: Int, b: Int) {
    println("Multiplication = " + (a * b))
}

fun divide(a: Int, b: Int) {
    println("Division = " + (a / b))
}

fun main() {
    val a = readln().toInt()
    val b = readln().toInt()

    add(a, b)
    subtract(a, b)
    multiply(a, b)
    divide(a, b)
}