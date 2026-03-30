fun main(){
// inheritance-is where the child class inherits from the parent class
// child class-subclass
// parent class-superclass


val dogObject=Dog()
dogObject.eat()
dogObject.bark()




}

 open class Animal{

     

     fun eat(){
          println("The animal can eat")
     }
}

     class Dog:Animal(){

          fun bark(){
               println("The animal can bark")
          }
     }
