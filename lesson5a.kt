fun main(){
     //  OOP-object oriented programming
     // OOP-Object-Oriented Programming (OOP) is a programming paradigm based on the concept of "objects," which contain data (attributes) and code methods. 

     val myobject=person()
     myobject.eat()
     myobject.speak()



}

class person {
     // state of class person

     var name="Jones"
     var age=23
     // methods/functions to class person

     fun speak(){
          println("The person $name can speak")
     }

     fun eat(){
          println("The person $name can eat")
     }

     fun yawn(){
          println("The person $name can yawn")
     }
}