class Dog(
    var name: String,
    var poroda: String,
    var rost: Int,
    var okras: String,
    var ves: Int,
    var harakter: String
) {
    fun Info(){
        println("Кличка - $name, Порода - $poroda, Рост - $rost" +
                "Окрас - $okras, Вес - $ves, Характер - $harakter")
    }
    fun ChangeName(newName: String){
        name = newName
    }
    fun DogGrow(newVes: Int){
        ves += newVes
    }
}