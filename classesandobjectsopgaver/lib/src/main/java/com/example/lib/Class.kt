package com.example.lib


fun main() {

    //opgave 1

    val cat1 = Cat("Molly", 16, "orange", 5)
    val cat2 = Cat("Cille", 6, "black", 2)
    val cat3 = Cat("Nuggi", 2, "white", 11)

    cat1.theCatMeows()
    cat2.theCatMeows()
    cat3.theCatMeows()

    //opgave2

    val tinderPerson1 = tinderProfile("Michael", 24, "male", "blonde", "blue")
    val tinderPerson2 = tinderProfile("Carla", 25, "female", "black", "green")
    val tinderPerson3 = tinderProfile("Ashley", 47, "female", "red", "blue")
    val tinderPerson4 = tinderProfile("Sebastian", 54, "male", "brown", "brown")

    tinderPerson1.matchedYou()
    tinderPerson1.whoIsThis()

    tinderPerson2.matchedYou()
    tinderPerson2.whoIsThis()

    tinderPerson3.matchedYou()
    tinderPerson3.whoIsThis()

    tinderPerson4.matchedYou()
    tinderPerson4.whoIsThis()

    val recipe1 = recipeClass("Pastel de papa", 200, "papas", "carne", "queso", 25)
    val recipe2 = recipeClass("milhojas", 150, "hojaldre", "manjar", "azucar glas", 5)
    val recipe3 = recipeClass("empanadas", 230, "masa de harina de maiz", "pollo", "queso", 15)

    recipe1.recipeWhatToDo()
    recipe2.recipeWhatToDo()
    recipe3.recipeWhatToDo()
}


//📝 Exercise 1 - level 1
//Create a Cat class. The class should have
//4 attributes that you choose
//1 method that you choose
//Create 2 instances of cats using the constructor!
//Now call the method on the two cat objects.

class Cat(
    var nameCat: String,
    var ageCat: Int,
    var colorCat: String,
    var weightCat: Int
) {
    fun theCatMeows() {
        println("${nameCat} says meow<3")

    }
}


//📝 Exercise 2 - level 1
//Create the classes modelling the following objects. Add both some relevant attributes and some relevant methods
//Think about what should go into the primary constructor and what should be set as attributes
//Think about what is data and what is behavior
//Instantiate at least one object per class

//A Tinder profile
class tinderProfile(
    var nameTinder: String,
    var ageTinder: Int,
    var genderTinder: String,
    var hairColor: String,
    var eyeColor: String
) {
    fun matchedYou() {
        println("${nameTinder} liked your profile!")
    }

    fun whoIsThis() {
        println("${nameTinder} is a ${ageTinder} year old ${genderTinder} and has ${hairColor} hair and ${eyeColor} eyes. ")
    }
}

//A musical instrument

class musicalInstrument(

)
//Recipe

class recipeClass(
    var nameRecipe: String,
    var degrees: Int,
    var ingredient1: String,
    var ingredient2: String,
    var ingredient3: String,
    var ovenTime: Int
) {
    fun recipeWhatToDo() {
        println(
            "to make a ${nameRecipe} start by preheating the oven to ${degrees} degrees. Take your ${ingredient1} and mix up with your ${ingredient2}. when that is all mixed up, take the ${ingredient3} and mix up with the rest. Put it all in a pot and put in the oven for ${ovenTime} minutes "
        )
    }
}
//📝 Exercise 3 - level 2
//Create a Product class for an online shop.
//Requirements:
//Properties:
//
//name: String
//price: Double
//
//Price cannot be negative (look into getter and setter!)
//Function:
//
//applyDiscount(percent: Int) where 10 means 10%
//Create a Product and print it. Then apply the discount, then print it again.


//📝 Exercise 3.1 - level 2
//Først kig koden igennem individuelt
//Forklar hvad koden gør for din sidemakker
//
//Brug de korrekte tekniske termer. Prøv at hjælpe hinanden med at være præcise i jeres sprog!
//Sammen skal i foreslå nogle ændringer til koden.
//
//Hvor kan den forbedres?
//Kan i lide måden koden virker?
//Hvad kan i ikke lide, etc.
//Dan en mening om koden. Smag på koden, hvad kan den, hvad kan den ikke
//Implementer de foreslåede ændringer
//Lad os sammen snakke om koden
//
//Copy
//class User(name: String, age: Double) {
//    var name = name
//    var age = age
//
//    fun updateName(newName: String) {
//        name = newName.trim()
//    }
//
//    fun haveBirthday() {
//        age = age + 1.0
//        println("Birthday! User is now $age years old")
//    }
//
//    override fun toString(): String {
//        return "User: $name ($age)"
//    }
//}
//
//class Account(user: User, balance: Double) {
//    var user = user
//    var balance = balance
//
//    fun deposit(amount: Double) {
//        balance = balance + amount
//    }
//
//    fun withdraw(amount: Double): Boolean {
//        if (amount <= balance) {
//            balance = balance - amount
//            return true
//        }
//        return false
//    }
//
//    fun monthlyFee() {
//        balance = balance - 29.0
//    }
//
//    override fun toString(): String {
//        return "Account of ${user.name} has balance $balance"
//    }
//}
//
//fun main() {
//    val user = User(" Alice ", 20)
//    val account = Account(user, 100.0)
//
//    user.updateName("Alice Johnson")
//
//    account.deposit(50.0)
//    account.withdraw(30.0)
//    account.monthlyFee()
//
//    user.haveBirthday()
//
//    println(user)
//    println(account)
//
//    account.balance = -100.0
//    println(account)
//}
//📝 Exercise 4 - level 3
//Create a class SocialMediaPost
//A SocialMediaPost has text, and likes. likes cannot be less than 0! And the text field cannot be an empty string
//
//It should have a function for adding a like, removing a like and editing the text
//A Feed
//
//A feed has a list of SocialMediaPost
//It should be possible to add and remove SocialMediaPost from a Feed
//It should be possible to display the Feed in the terminal. Complete with likes and text
//📝 Exercise 5 - level 3
//Create classes for a todolist app.
//TodoItem
//
//Has a name, can be checked out, and can be favorited
//TodoList is a list that holds TodoItems
//
//TodoItems can be removed and added from the list
//The TodoList should also be able to display the TodoItems
//Create a menu where a user can
//Create a TodoItem
//Check out a TodoItem
//Remove a TodoItem