fun main() {

    val num1: Int = 80
    val num2: Int = 20

    // addition
    val addition = num1 + num2
    println("addition is: $addition")

    // subtraction
    val subtraction = num1 - num2
    println("subtraction is: $subtraction")

    // multiplication
    val multiplication = num1 * num2
    println("multiplication is: $multiplication")

    // division
    val division = num1 / num2
    println("division is: $division")

    // modulus
    val modulus = num1 % num2
    println("modulus is: $modulus")


//     simple interest
    val principal: Double = 1000.0
    val rate: Double = 5.0
    val time: Double = 2.0

    val simpleInterest = (principal * rate * time) / 100
    println("Simple Interest is: $simpleInterest")

//     BMI 
    val weight: Double = 70.0 // in kilograms
    val height: Double = 1.75 // in meters

    val bmi = weight / (height * height)
    println("BMI is: $bmi")
}