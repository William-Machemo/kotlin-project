fun main(){

var myobject=Square()
     myobject.perimeter()
     myobject.area()
}

class Square{
     var length=5
     

      fun area(){

     var area=length*length
          println("The area of a square is:$area")
     }

     fun perimeter(){
          var perimeter=length*4
          println("The perimeter is :$perimeter")
     }
}