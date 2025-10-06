//fun main() {
//    greetPlayer()
//    showChatMessage( "Добрый день!")
//    createCharacter("Арагорн")
//    createCharacter("Леголас", 15)
//    createCharacter("Гендальф", 60, "Маг")
//    val damage = calculateDamage(10, 1.5)
//    println("Урон: $damage")
//    println(sum(10,15.0))
//    val sum = fun(x: Int, y: Int):Int = x + y
//    println(sum)
//    println(
//        fun(a: Int,b: Int): Int{
//            return a + b
//        }
//            (10,20)
//    )
//}
//    val hello: () -> Unit = { println("hello") }
//    hello()
//    attack("Goblin")
//    val numbers = listOf(14,22,37,41,57, 34, 11, 10)
//    val doubled = numbers.filter { it % 2 == 0}
//    println(doubled)
//    applyEffect { it + 50 }
//    val kills = createCounter()
//    println(kills())
//    println(kills())
//}
//
//fun createCounter(): () -> Int{
//    var count = 0
//    return {++count}
//}
//
//fun applyEffect(effect:(Int) -> Int){
//    val health = 100
//    println("New health: ${effect(health)}")
//}
//val sum1 = fun(x: Int, y: Int): Int{
//    return x + y
//}
//val sum2 = fun(x: Int, y: Int): Int = x + y
//val sum3 = {x: Int, y: Int -> x + y}
//val sum4: (Int,Int) -> Int = {x, y -> x + y}
//
//
//val attack = {enemy: String -> println("Аттакован $enemy") }
//val greet = fun(name:String){
//    println("$name")
//}
//
//fun greetPlayer() = println("Привет игрок!")
//
//fun showChatMessage(text: String) = println(text)
//
//fun showPlayerStats(name: String, health: Int) = println("Игрок: $name | здоровье: $health")
//
//fun createCharacter(name: String, level: Int = 1, classType: String = "Новичок") = println("Игрок: $name | уровень: $level | класс: $classType ")
//
//fun calculateDamage(baseDamage: Int, multiplier: Double): Int{
//    return(baseDamage * multiplier).toInt()
//}
//
//fun showMessage(text: String): Unit = println(text)
//
//fun sum(a: Int, b:Int):Int = a + b
//fun sum(a: Double, b:Double):Double = a + b
//fun sum(a: Int, b:Double):Double = a + b
//fun sum(a: Double, b:Int):Double = a + b
//fun sum(a: Int, b:Int, c:Int):Int = a + b + c

