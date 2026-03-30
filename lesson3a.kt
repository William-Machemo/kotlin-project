fun main(){
     // Iterative statements
// For loop- it execute a block of code in a given number of times
for (number in 1..10){
     println(number)
}
println("................................")
for(counter in 20..30){
     println("The counter is:$counter")
}
println("........................")
// step- makes the number printed to skip two numbers
for(number in 1..20 step 2){
     println("The number is :$number")
}
println(".............................")
for(number in 50..100 step 5){
     println("The number is :$number")
}
for(i in 10 downTo (1)){
     println("The i is :${i}")
}
}