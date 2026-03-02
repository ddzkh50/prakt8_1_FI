fun main()
{
    try {
        println("Сколько собак создать")
        val n = readln().toInt()
        val dogs = Array(n) {
            println("Введите в каждую строчку: кличку, породу, рост, корас, вес, характер")
            val tempName = readln()
            val tempPoroda = readln()
            val tempRost = readln().toInt()
            val tempOkras = readln()
            val tempVes = readln().toInt()
            val tempharakter = readln()

            Dog(tempName, tempPoroda, tempRost, tempOkras, tempVes, tempharakter)
        }
        println("Список собак")
        for (dog in dogs) {
            dog.Info()
        }
        var str: String = ""
        var i: Int
        while (str != "stop") {
            println("1 - сделать собку крупнее, 2 - Сменить имя или введи stop")
            str = readln()
            println("Введите какую собку выбрать")
            i = readln()!!.toInt()
            when (str) {
                "1" -> {
                    dogs[i].DogGrow(readln()!!.toInt())
                }
                "2" -> {
                    dogs[i].ChangeName(readln())
                }
                else -> println("Неправильный ввод")
            }
        }
    } catch (e: Exception){}
}