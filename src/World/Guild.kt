package world

import World.Quest

fun main() {
//    val quest = World.Quest()
//
//    print("Введите название квеста: ")
//    val title = readln()
//    print("Введите время выполнения (в часах): ")
//    val duration = readln().toInt()
//    print("Введите награду (в монетах): ")
//    val reward = readln().toInt()
//    print("Введите уровень сложности: ")
//    val difficulty = readln()
//
//    quest.title = title
//    quest.duration = duration
//    quest.reward = reward
//    quest.difficulty = difficulty
//
//    println("Название квеста: ${quest.title} Время выполнения: ${quest.duration} Награда: ${quest.reward} золотых Уровень сложности: ${quest.difficulty}")
//
//    quest.printInfo()
//
//    quest.init(title, duration, reward, difficulty)
//
//    quest.init(
//        title = "Охота на тролля",
//        reward = 500,
//        duration = 3,
//        difficulty = "Средний"
//    )

//    val quests = mutableListOf<Quest>()
//
//    for (i in 1..3) {
//        println("Добавим квест #$i")
//
//        print("Название: ")
//        val qTitle = readln()
//        print("Время (ч): ")
//        val qDuration = readln().toInt()
//        print("Награда: ")
//        val qReward = readln().toInt()
//        print("Сложность: ")
//        val qDifficulty = readln()
//
//        // Правильный способ - создание через конструктор
//        val q = Quest(qTitle, qDuration, qReward, qDifficulty)
//        quests.add(q)
//        println()
//    }
//
//    println("Все доступные квесты:")
//    for (q in quests) {
//        q.printInfo()
    val quest = Quest(title = "Побег из замка", duration = 5, reward = 700, difficulty = "Сложный")
    println("Квест сложный? ${quest.isHard()}")
    val easyQuest = Quest(title = "Сбор трав", duration = 2, reward = 100, difficulty = "Лёгкий")
    println("Квест сложный? ${easyQuest.isHard()}")
}