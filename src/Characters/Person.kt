package characters

import Characters.Hero
import World.Quest

fun main() {
    /*
    val naruto: Characters.Hero = Characters.Hero()
    println("Имя: ${naruto.name} \nПол: ${naruto.gender} \nКласс: ${naruto.role} \nЗдоровье: ${naruto.hp} \nМана; ${naruto.mp}")
    naruto.name = "Наруто Узумаки"
    naruto.gender = "Мужской"
    naruto.role = "Хокаге"
    naruto.hp = 200
    naruto.mp = 150
    println("Имя: ${naruto.name} \nПол: ${naruto.gender} \nКласс: ${naruto.role} \nЗдоровье: ${naruto.hp} \nМана; ${naruto.mp}")
    println()
    val sasuke = Characters.Hero()
    sasuke.name = "Саске Учиха"
    sasuke.gender = "Мужской"
    sasuke.role = "Шиноби-отступник"
    sasuke.hp = 120
    sasuke.mp = 180
    println("Имя: ${sasuke.name} \nПол: ${sasuke.gender} \nКласс: ${sasuke.role} \nЗдоровье: ${sasuke.hp} \nМана; ${sasuke.mp}")
    println()
    val godjo = Characters.Hero()
    godjo.name = "Сатору годжо"
    godjo.gender = "Мужской"
    godjo.role = "Перекач"
    godjo.hp = 1000
    godjo.mp = 1000
    println("Имя: ${godjo.name} \nПол: ${godjo.gender} \nКласс: ${godjo.role} \nЗдоровье: ${godjo.hp} \nМана; ${godjo.mp}")
    println()
    */
    /*
    val hero = Characters.Hero()
    print("Введите имя героя: ")
    hero.name = readln()
    print("Введите пол героя: ")
    hero.gender = readln()
    print("Введите класс героя: ")
    hero.role = readln()
    print("Введите здоровье героя: ")
    hero.hp = readln().toInt()
    print("Введите ману героя: ")
    hero.mp = readln().toInt()
    println("Имя: ${hero.name} \nПол: ${hero.gender} \nКласс: ${hero.role} \nЗдоровье: ${hero.hp} \nМана; ${hero.mp}")
     */
    /*
    val hero = Characters.Hero()
    hero.sayHello()
    hero.showStats()
    hero.meditate()
    hero.takeDamage()
     */
    /*
    val hero = Characters.Hero()
    hero.name = "Маг"
    hero.hp = 50
    hero.mp = 30
    hero.showStats()
    hero.castSpell()
    hero.castSpell()
    hero.castSpell()
    hero.castSpell()
    hero.showStats()
    hero.heal()
    hero.heal()
    hero.heal()
    hero.showStats()
     */
    /*
    val hero = Characters.Hero()
    hero.greet(hero.name)
    hero.greet("Наруто")
     */
    /*
    val hero = Characters.Hero()
    hero.takeDamage(30)
    hero.takeDamage(20)
     */
    fun main() {
        val hero = Hero(name = "Артур", level = 4)

        val easyQuest = Quest(title = "Сбор трав", duration = 2, reward = 100, difficulty = "Лёгкий")
        val hardQuest = Quest(title = "Охота на дракона", duration = 10, reward = 1000, difficulty = "Сложный")

        hero.canAcceptQuest(easyQuest)
        hero.canAcceptQuest(hardQuest)
    }

}