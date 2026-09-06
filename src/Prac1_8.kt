fun main() {

    // Creating an array
    var a = IntArray(5)

    println("Enter 5 array values:")

    for (i in 0 until 5) {
        print("a[$i] = ")
        a[i] = readLine()!!.toInt()
    }

    println("Entered Array:")
    println(a.joinToString())

    // Built-in sorting
    println("\nWith Built-in Function")
    a.sort()

    println("After Sorting:")
    println(a.joinToString())


    // Another array for sorting without built-in function
    var b = IntArray(5)

    println("\nEnter 5 values for second array:")

    for (i in 0 until 5) {
        print("b[$i] = ")
        b[i] = readLine()!!.toInt()
    }

    println("Before Sorting:")
    println(b.joinToString())

    // Sorting without built-in function
    for (i in 0 until 5) {
        for (j in i + 1 until 5) {

            if (b[i] > b[j]) {
                var temp = b[i]
                b[i] = b[j]
                b[j] = temp
            }
        }
    }

    println("After Sorting without Built-in Function:")
    println(b.joinToString())
}