fun main(){
     var planets=arrayOf("Mercury","Venus","Earth","Mars","Jupiter","Saturn","Uranus")
     
     for (planet in planets){
     println(planet)
}
println("..................................................")
var cars=arrayOf("Nissan","Mercedes","Toyota","Bmw","Lamborgini")
for (car in cars){
println(car)
}

var number=arrayOf(10,20,30,40)
     number[0]=50
     println(number.joinToString())
}
