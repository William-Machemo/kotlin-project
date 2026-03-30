fun main(){

addNumbers()
subtractNumbers()
bmi()
multiplyNumbers()
modulusNumbers()
divideNumbers()

}
// Addition
fun addNumbers(){
    var num1=20
    var num2=30
    var sum=num1+num2
     println("The sum is:$sum")
}
fun subtractNumbers(){
     var num1=496
     var num2=122
     var subtraction=num1-num2
     println("The subtraction is:$subtraction")
}
fun multiplyNumbers(){
     var num1=496
     var num2=122
     var multiplication=num1-num2
     println("The product is:$multiplication")
     
}
fun modulusNumbers(){
     var num1=496
     var num2=122
     var modulus=num1%num2
     println("The modulus is:$modulus")
}

fun bmi(){
     var weight=49.6
     var height=12.2
     var bmi=weight/(height*height)
     println("The BMI is:$bmi")
}fun divideNumbers(){
     var num1=496
     var num2=12
     var division=num1/num2
     println("The division is:$division")
}