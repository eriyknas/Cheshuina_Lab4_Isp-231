import kotlin.random.Random

fun getGameChoice(optionsParam: Array<String>): String {
    return optionsParam[Random.nextInt(optionsParam.size)]
}

fun getUserChoice(optionsParam: Array<String>): String {
    var isValidChoice = false
    var userChoice = ""

    while (!isValidChoice) {
        println("\nДоступные варианты: ${optionsParam.joinToString(", ")}")
        print("Ваш выбор: ")

        val userInput = readLine()?.trim()
        if (userInput != null && userInput in optionsParam) {
            isValidChoice = true
            userChoice = userInput
        } else {
            println("Неверный ввод. Пожалуйста, выберите один из доступных вариантов.")
        }
    }
    return userChoice
}

fun printResult(userChoice: String, gameChoice: String) {
    println("\n=== РЕЗУЛЬТАТ ===")
    println("Вы выбрали: $userChoice")
    println("Компьютер выбрал: $gameChoice")

    val result = when {
        userChoice == gameChoice -> "Ничья!"
        (userChoice == "Камень" && gameChoice == "Ножницы") ||
                (userChoice == "Бумага" && gameChoice == "Камень") ||
                (userChoice == "Ножницы" && gameChoice == "Бумага") -> "Вы победили!"
        else -> "Вы проиграли!"
    }
    println("Результат: $result")
}

fun main() {
    val options = arrayOf("Камень", "Бумага", "Ножницы")
    var playAgain = true
    println("=== ИГРА КАМЕНЬ-НОЖНИЦЫ-БУМАГА ===")
    println("Правила:")
    println("• Камень бьёт Ножницы")
    println("• Бумага бьёт Камень")
    println("• Ножницы бьют Бумагу")
    while (playAgain) {
        println("\n" + "=".repeat(40))
        val gameChoice = getGameChoice(options)
        val userChoice = getUserChoice(options)
        printResult(userChoice, gameChoice)
        print("\nХотите сыграть ещё раз? (да/нет): ")
        val answer = readLine()?.trim()?.lowercase()
        playAgain = answer == "да" || answer == "д" || answer == "yes" || answer == "y"
    }
    println("\nСпасибо за игру! До свидания!")
}