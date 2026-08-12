# Practical-1: Kotlin Programming Concepts

## Aim

To develop Kotlin programs demonstrating basic programming concepts such as variables, type conversion, user input, control flow, functions, recursion, arrays, ArrayLists, classes, constructors, operator overloading, and matrix operations.

---

## Software Requirements

- **Programming Language:** Kotlin
- **IDE:** Android Studio / IntelliJ IDEA
- **JDK:** Java Development Kit
- **Platform:** Android / JVM

---

# Practical Contents

## 1.1 Store & Display Values in Different Variables

Create variables using different Kotlin data types and display their values.

### Data Types Covered

- `Int` – Integer values
- `Double` – Decimal values with high precision
- `Float` – Decimal values
- `Long` – Large integer values
- `Short` – Small integer values
- `Byte` – Very small integer values
- `Char` – Single character
- `Boolean` – `true` or `false`
- `String` – Collection of characters/text

### Example

```kotlin
val age: Int = 20
val salary: Double = 25000.50
val percentage: Float = 85.5f
val population: Long = 1000000L
val marks: Short = 90
val number: Byte = 10
val grade: Char = 'A'
val passed: Boolean = true
val name: String = "Sahil"

println(age)
println(salary)
println(percentage)
println(population)
println(marks)
println(number)
println(grade)
println(passed)
println(name)
```

---

## 1.2 Type Conversion

Kotlin does not automatically convert numeric data types. Explicit conversion functions are used.

### Common Conversion Functions

| Conversion | Function |
|---|---|
| Int → Double | `toDouble()` |
| Int → Float | `toFloat()` |
| Int → Long | `toLong()` |
| String → Int | `toInt()` |
| String → Double | `toDouble()` |
| Double → Int | `toInt()` |

### Example

```kotlin
val num: Int = 10
val doubleNum = num.toDouble()

val str1 = "25"
val intNum = str1.toInt()

val str2 = "25.5"
val decimalNum = str2.toDouble()

println(doubleNum)
println(intNum)
println(decimalNum)
```

---

## 1.3 Scan Student's Information

Accept student information from the user and display all entered details.

### Information Collected

- Student Name
- Enrollment Number
- Branch
- Semester
- College Name
- Age

### Example

```kotlin
print("Enter Name: ")
val name = readLine()

print("Enter Enrollment No: ")
val enrollment = readLine()

print("Enter Branch: ")
val branch = readLine()

print("Enter Semester: ")
val semester = readLine()

println("\nStudent Information")
println("Name: $name")
println("Enrollment No: $enrollment")
println("Branch: $branch")
println("Semester: $semester")
```

---

## 1.4 Check Odd or Even Numbers

Determine whether a number is odd or even using a conditional expression inside `println()`.

### Example

```kotlin
print("Enter a number: ")
val num = readLine()!!.toInt()

println(if (num % 2 == 0) "Even Number" else "Odd Number")
```

### Logic

- If `number % 2 == 0`, the number is **Even**.
- Otherwise, the number is **Odd**.

---

## 1.5 Display Month Name

Use Kotlin's `when` expression to display the month name based on the month number entered by the user.

### Example

```kotlin
print("Enter month number: ")
val month = readLine()!!.toInt()

val monthName = when (month) {
    1 -> "January"
    2 -> "February"
    3 -> "March"
    4 -> "April"
    5 -> "May"
    6 -> "June"
    7 -> "July"
    8 -> "August"
    9 -> "September"
    10 -> "October"
    11 -> "November"
    12 -> "December"
    else -> "Invalid Month"
}

println(monthName)
```

---

## 1.6 User-Defined Function

Create a user-defined function to perform arithmetic operations on two numbers.

### Operations

- Addition
- Subtraction
- Multiplication
- Division

### Example

```kotlin
fun calculate(a: Double, b: Double) {
    println("Addition: ${a + b}")
    println("Subtraction: ${a - b}")
    println("Multiplication: ${a * b}")
    println("Division: ${a / b}")
}

fun main() {
    calculate(20.0, 5.0)
}
```

---

## 1.7 Factorial Calculation with Recursion

Calculate the factorial of a number using a recursive function.

### Formula

```text
n! = n × (n-1) × (n-2) × ... × 1
```

For example:

```text
5! = 5 × 4 × 3 × 2 × 1
5! = 120
```

### Example

```kotlin
fun factorial(n: Int): Int {
    if (n <= 1)
        return 1
    return n * factorial(n - 1)
}

fun main() {
    print("Enter a number: ")
    val n = readLine()!!.toInt()

    println("Factorial = ${factorial(n)}")
}
```

---

## 1.8 Working with Arrays

This section demonstrates different array operations and looping techniques in Kotlin.

### Array Operations Covered

- `Arrays.deepToString()`
- `contentDeepToString()`
- `joinToString()`
- Array traversal
- `range`
- `downTo`
- `until`
- Sorting without built-in functions
- Sorting using built-in functions

### Example: Printing an Array

```kotlin
val arr = intArrayOf(5, 2, 8, 1, 3)

println(arr.joinToString())
```

### Example: 2-D Array

```kotlin
val matrix = arrayOf(
    intArrayOf(1, 2),
    intArrayOf(3, 4)
)

println(matrix.contentDeepToString())
```

### Loop Using Range

```kotlin
for (i in 0..4) {
    println(i)
}
```

### Loop Using `until`

```kotlin
for (i in 0 until 5) {
    println(i)
}
```

### Loop Using `downTo`

```kotlin
for (i in 5 downTo 1) {
    println(i)
}
```

### Sorting Without Built-in Function

Bubble Sort can be used to sort an array manually.

```kotlin
val arr = intArrayOf(5, 2, 8, 1, 3)

for (i in arr.indices) {
    for (j in 0 until arr.size - i - 1) {
        if (arr[j] > arr[j + 1]) {
            val temp = arr[j]
            arr[j] = arr[j + 1]
            arr[j + 1] = temp
        }
    }
}

println(arr.joinToString())
```

### Sorting Using Built-in Function

```kotlin
val arr = intArrayOf(5, 2, 8, 1, 3)

arr.sort()

println(arr.joinToString())
```

---

## 1.9 Find Maximum Number from ArrayList

Create an `ArrayList` of integers and find the maximum value.

### Example

```kotlin
val numbers = arrayListOf(10, 25, 5, 40, 15)

var max = numbers[0]

for (num in numbers) {
    if (num > max) {
        max = num
    }
}

println("Maximum Number: $max")
```

### Output

```text
Maximum Number: 40
```

---

## 1.10 Class and Constructor Creation

Create a `Car` class containing properties and functions for calculating and displaying car information.

### Car Properties

- Type
- Model
- Price
- Owner
- Miles Driven

### Functions

- Get car information
- Get original car price
- Calculate current car price
- Display car information

### Example

```kotlin
class Car(
    val type: String,
    val model: String,
    val price: Double,
    val owner: String,
    val milesDriven: Double
) {

    fun getCarInfo() {
        println("Type: $type")
        println("Model: $model")
        println("Owner: $owner")
        println("Miles Driven: $milesDriven")
    }

    fun getOriginalPrice(): Double {
        return price
    }

    fun getCurrentPrice(): Double {
        return price - (milesDriven * 0.10)
    }

    fun displayCarInfo() {
        getCarInfo()
        println("Original Price: $price")
        println("Current Price: ${getCurrentPrice()}")
    }
}

fun main() {
    val car = Car(
        "SUV",
        "Creta",
        1500000.0,
        "Sahil",
        20000.0
    )

    car.displayCarInfo()
}
```

---

# 1.11 Operator Overloading and Matrix Operations

## Operator Overloading

Operator overloading allows operators such as `+`, `-`, and `*` to work with user-defined classes.

In Kotlin, operators are overloaded using special functions such as:

```kotlin
operator fun plus()
operator fun minus()
operator fun times()
```

For example:

```kotlin
matrix1 + matrix2
```

can internally call:

```kotlin
matrix1.plus(matrix2)
```

---

## Matrix Class

A `Matrix` class can be created to perform:

- Matrix Addition
- Matrix Subtraction
- Matrix Multiplication
- Customized matrix output using `toString()`

### Example

```kotlin
class Matrix(
    private val data: Array<IntArray>
) {

    operator fun plus(other: Matrix): Matrix {
        val result = Array(data.size) { IntArray(data[0].size) }

        for (i in data.indices) {
            for (j in data[0].indices) {
                result[i][j] = data[i][j] + other.data[i][j]
            }
        }

        return Matrix(result)
    }

    operator fun minus(other: Matrix): Matrix {
        val result = Array(data.size) { IntArray(data[0].size) }

        for (i in data.indices) {
            for (j in data[0].indices) {
                result[i][j] = data[i][j] - other.data[i][j]
            }
        }

        return Matrix(result)
    }

    operator fun times(other: Matrix): Matrix {
        val result = Array(data.size) {
            IntArray(other.data[0].size)
        }

        for (i in data.indices) {
            for (j in other.data[0].indices) {
                for (k in other.data.indices) {
                    result[i][j] += data[i][k] * other.data[k][j]
                }
            }
        }

        return Matrix(result)
    }

    override fun toString(): String {
        return data.joinToString("\n") {
            it.joinToString(" ")
        }
    }
}

fun main() {
    val matrix1 = Matrix(
        arrayOf(
            intArrayOf(1, 2),
            intArrayOf(3, 4)
        )
    )

    val matrix2 = Matrix(
        arrayOf(
            intArrayOf(5, 6),
            intArrayOf(7, 8)
        )
    )

    println("Addition:")
    println(matrix1 + matrix2)

    println("\nSubtraction:")
    println(matrix1 - matrix2)

    println("\nMultiplication:")
    println(matrix1 * matrix2)
}
```

---

# Concepts Covered

| Practical | Concept |
|---|---|
| 1.1 | Variables and Data Types |
| 1.2 | Type Conversion |
| 1.3 | User Input |
| 1.4 | Conditional Expression |
| 1.5 | `when` Expression |
| 1.6 | User-Defined Functions |
| 1.7 | Recursion |
| 1.8 | Arrays and Loops |
| 1.9 | ArrayList |
| 1.10 | Classes and Constructors |
| 1.11 | Operator Overloading and Matrix Operations |

---

# Conclusion

This practical demonstrates the fundamental features of the Kotlin programming language. It covers basic data types and type conversion along with input handling, conditional statements, `when` expressions, functions, recursion, arrays, ArrayLists, classes, constructors, operator overloading, and matrix operations.

These concepts form the foundation for developing Kotlin applications and Android applications.
