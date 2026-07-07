fun factorial(n: Int): Long {
    return if (n == 0 || n == 1)
        1
    else
        n * factorial(n - 1)
}

fun main() {
    print("Enter a valid number: ")
    val num = readLine()!!.toInt()

    val res = factorial(num)

    println("Factorial of $num = $res")
}