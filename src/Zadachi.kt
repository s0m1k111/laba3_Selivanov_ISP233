import kotlin.random.Random

fun main() {
    //Задача 1
    /*val target = Random.nextInt(1, 51)
    println("Угадай число от 1 до 50")

    while (true) {
        print("Введи число: ")
        val input = readln().toInt()

        when {
            input < target -> println("Загаданное число больше.")
            input > target -> println("Загаданное число меньше.")
            else -> {
                println("Поздравляю! Ты угадал число: $target")
                break
            }
        }
    }*/
    //Задача 2
    /*print("Введите текст: ")
    val vvod = readln()
    val glasnie = setOf('a', 'e', 'i', 'o', 'u', 'а', 'е', 'ё', 'и', 'о', 'у', 'ы', 'э', 'ю', 'я')
    var count = 0

    for (i in vvod.lowercase()) {
        if (i in glasnie) {
            count++
        }
    }
    println("Кол-во гласных: $count")*/
    //Задача 3
    /*print("Введите число N: ")
    val n = readln().toInt()
    for (i in 1..n) {
        print("$i ")
    }*/
    //Задача 4
    /*val verx = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    val niz = "abcdefghijklmnopqrstuvwxyz"
    val cifri = "0123456789"
    val spec = "!@#$%^&*()_+-=[]{}|;:,.<>?"
    val vse = verx+niz+cifri+spec
    val dlina = Random.nextInt(8,17)
    var pasik = ""
    pasik += niz[Random.nextInt(niz.length)]
    pasik+= verx[Random.nextInt(verx.length)]
    pasik+= cifri[Random.nextInt(cifri.length)]
    pasik+= spec[Random.nextInt(spec.length)]
    for( i in 5..dlina){
        val randomniy=Random.nextInt(vse.length)
        pasik+=vse[randomniy]
    }
    println("Твой пароль: $pasik")*/
    //Задача 5
    /*print("Твое имя:")
    val imya = readln()
    print("Твоя любимая игра?")
    val vopros1 = readln()
    print("Твой?")
    val vopros2 = readln()
    print("Хз?")
    val vopros3 = readln()
    val otzovi= listOf("Ты крутой!","GJ!","NT","Ну можно и лучше я думаю")
    val random=otzovi.random()
    println("Имя:$imya")
    println("Твоя любимая игра: $vopros1")
    println("Твой: $vopros2")
    println("Хз: $vopros3")
    println("Отзыв: $random")*/
    //Задача 6
    /*print("N: ")
    val n = readln().toInt()
    var suma = 0
    for (i in 1..n) {
        suma += i
    }
    println("Сумма от 1 до $n = $suma")*/
    //Задача 7
    /*for (i in 1..10){
        val kybik=Random.nextInt(1,7)
        println("$kybik")
    }*/
    //Задача 8
    /*val kazik1=Random.nextInt(1,7)
    val kazik2=Random.nextInt(1,7)
    val kazik3=Random.nextInt(1,7)
    println("$kazik1,$kazik1,$kazik1")
    if(kazik1==kazik2 && kazik2==kazik3){
        print("Джекпот!")
    }*/
    //Задача 9
    /*var chet=Random.nextInt(100,1001)
    var dni = 1
    println("На счету $chet")
    while (chet>0){
        val snyli=Random.nextInt(10,101)
        if (snyli>chet){
            println("День: $dni сняли: ${chet} рублей, осталось 0")
            chet=0
        }else{
            chet-=snyli
            println("День: $dni сняли: $snyli руб, осталось: $chet руб")
        }
        dni+=1
    }
    println("денег больше нет, ты бомж чел")*/
    //Задача 10
    val den = listOf("Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота", "Воскресенье")
    for (i in den){
        val temp = Random.nextInt(-10,31)
        if (temp<0){
            println("$i: $temp °C(ниже нуля)")
        }
    }
}