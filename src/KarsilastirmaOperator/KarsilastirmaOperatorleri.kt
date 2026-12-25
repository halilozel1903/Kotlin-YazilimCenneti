package KarsilastirmaOperator

fun main() {

    val number1 = 14
    val number2 = 7
    var result: Boolean

    // false, because number1 is not less than number2
    result = number1 < number2
    println("$number1 < $number2 : $result")

    // true, because number1 is greater than number2
    result = number1 > number2
    println("$number1 > $number2 : $result")

    // false, because number1 is neither less than nor equal to number2
    result = number1 <= number2
    println("$number1 <= $number2 : $result")

    // true, because number1 is greater than number2
    result = number1 >= number2
    println("$number1 >= $number2 : $result")

    // false, because the numbers are not equal
    result = number1 == number2
    println("$number1 == $number2 : $result")

    // true, because the numbers are not equal
    result = number1 != number2
    println("$number1 != $number2 : $result")
}
