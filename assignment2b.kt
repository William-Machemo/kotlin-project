fun main(){
     // using if statements or when statements,create a progrram to find if given year is leap or not

     val year=2020
     if (year%4==0){
          println("Year is leap")
          
     }

     else {
          println("Year is not leap")
     }

     val yearr=2043
     
     when{
       (yearr%4==0)-> println("Leap year")
         
     
     else->println("Not leap")
    }

    //using if statements check if a given number is ODD or EVEN


    val num=43
    if (num%2==0){
     println("Even")
    }
    else {
     println("Odd")
    }
} 

