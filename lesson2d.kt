fun main(){
// logical and.......&&
// logical or \\
// logical not |

val marks=49
if (marks>0 && marks<=30){
     println("below average")
}
else if(marks>30 && marks<=50){
     println("average")
}
else if(marks>51 && marks<=71){
     println("Above average")
}
else if(marks>71 && marks<=100){
     println("you passed")
}

else{
     println("invalid marks")
}

}