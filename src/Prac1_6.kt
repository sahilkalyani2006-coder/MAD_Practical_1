fun main()
{
    println("Enter a 2 numbers: ")
    val n = readln().toInt()
    val m = readln().toInt()
    println(add(n,m))
}
fun add(n: Int, m: Int): Int {
    return n + m
}