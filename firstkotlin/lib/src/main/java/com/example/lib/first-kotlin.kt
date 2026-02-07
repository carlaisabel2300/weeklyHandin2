package com.example.lib


fun main() {


//Opgave 1 - Level 1
//Do these steps one step at a time! Think about what type of data should be stored
//in the different variables
//Create a variable called age (no reassignment!)
//Assign age to be your age

    var age: Int;


//Create another variable called height

    var height: Double = 165.5;
    println(height)


//Assign height to be your height in meter

    height = 1.65;

    age = 25;
    age = 26;
    age = 27;
    println(age)

//Create the variable shoeSize and assign it to be your shoesize

    var shoeSize: Int = 40;

//Create a variable called name and assign this to your name

    var nameTag: String = "Carla";


//Opgave 2 - Level 1
//Convert a string to uppercase


    var convertToUppercase: String = "bobby marlon";

    println(convertToUppercase.uppercase());


//Get the character on index 3

    println(convertToUppercase[3]);

//Print the index of a character in the string

    println(convertToUppercase[8]);

//Concatenate two different strings

    val greeting1: String = "Hello ";
    val greeting2: String = "sweetie "
    val greeting3: String = "xoxo"

    println(greeting1 + greeting2 + greeting3)

//Check these strings are equal to each other. Uppercases should be ignored!
//hello, ollhe should print false
//bike, banana should print false
//name, NaMe should print true
//yes, yes should print true


    //første forsøg

    var string1: String = "hello";
    var string2: String = "ollhe";
    var string3: String = "bike";
    var string4: String = "banana";
    var string5: String = "name";
    var string6: String = "NaMe";
    var string7: String = "yes";
    var string8: String = "yes";


    println(string1.lowercase() == string2.lowercase())
    println(string3.lowercase() == string4.lowercase())
    println(string5.lowercase() == string6.lowercase())
    println(string7.lowercase() == string8.lowercase())


    //meget nemmere
    //lav en funktion

    fun sameString(a: String, b: String): Boolean {
        return a.lowercase() == b.lowercase()
    }

    println(sameString("bike", "banana"))
    println(sameString("hello", "ollhe"))
    println(sameString("name", "NaMe"))
    println(sameString("yes", "yes"))


//Opgave 3 - level 1
//Create a program that calculates and prints the sum of all even numbers between 1 and 50 using a for loop.


//Opgave 4 - level 2
//Create a List. Add some prices to the List. Now find the second largest integer in that array


//Opgave 5 - level 1
//Assign three variables sideA, sideB, and sideC representing the lengths of a triangle's sides. Use conditionals to determine and print the type of triangle:
//If all sides are equal, print "Equilateral triangle".
//If exactly two sides are equal, print "Isosceles triangle".
//If all sides are different, print "Scalene triangle".
//If the sides cannot form a valid triangle (the sum of any two sides must be greater than the third), print "Not a valid triangle".


//Opgave 6 - level 1
//Create a program that takes an integer (1-7) representing a day of the week (1 for Monday, 7 for Sunday) and prints whether it's a weekday or weekend using a when expression.


//Exercise 7 - level 2
//Write a program that loops through the numbers from 1 to 100. For each number, use conditionals to check the following:
//If the number is a perfect square and even, print the number and its square root.

    //fun opgave7() {
        //for (i in 1 ≥..≤100) {
           ///val isPerfect = Math.sqrt(x = i.toDouble());
           // println(isPerfect)
      //  }
   // }
//If not, continue to the next number without printing.
//A perfect square is an integer that is the square of an integer (e.g., 16 is a perfect square because it is 4 squared).


//Opgave 8 - level 2
//Simulate the growth of a population starting with 1,000 individuals. Each year, the population
// increases by 5%. Use a loop to calculate and print the population at the end of each year for up to 10 years.
// If at any point the population exceeds 1,500, print "Population has exceeded 1,500" and stop the simulation.


//Opgave 9 - level 2
//Write some code that prompts the user to provide a number, computes the half of the number and
// prints the result with a friendly message
//Research how inputs work in Kotlin


//Opgave 1 - Level 1
//Write variables to represent a rectangle:
//Height of 8.5
//Width of 5.5
//Create a function that computes the area and the perimeter of the rectangle and print the results

    var RectangleHeight: Double = 8.5
    var RectangleLength: Double = 5.5

    // option 1
    fun rectanglePerimeter(): Double {
        return (RectangleHeight * 2) + (RectangleLength * 2)
    }

    fun rectangleArea(): Double {
        return RectangleHeight * RectangleLength
    }

    println(rectanglePerimeter())
    println(rectangleArea())



//Opgave 2 - level 2
//Write a Kotlin function that takes two integers and then prints
//the sum, the difference, the product, the average
//the distance (the difference between integer, can only be positive)
//the maximum (the larger of the two integers)
//the minimum (smaller of the two integers)
//Here is an example:


fun twoIntergers(number1: Int = 25, number2: Int = 5) {

    val theSum: Int = number1 + number2;
    println(theSum)

    val theDifference: Int =  number1 - number2;
    println(theDifference)

    val theProduct: Int = number1 * number2;
    println(theProduct)

    val theAverage: Int = number1 * number2 / 2;
    println(theAverage)

}

twoIntergers()


//Opgave 3 - level 2
//Write a function that uses the filter function to filter all numbers of the list below greater than 10

val prices = mutableListOf(3, 6, 87, 99, 100, 101, -6)



//Opgave 4 - level 2
//Write a function that takes an array of strings and returns an array with each strings length -
// if the strings has a length above 5 otherwise return 0 on the index.
//Hint: Use the map function.
//
//Copy
//val inputStrings = listOf("apple", "banana", "kiwi", "strawberry", "pear")
//val result = transformStringsLength(inputStrings)
//println(result) // Output: [0, 6, 0, 10, 0]
//Opgave 5 - level 2
//Write a function that takes a list of degrees in fahrenheit and returns and array with each degree in celcius.
//Hint: Use the map function.
//Opgave 6 - level 2
//Define a function called greetPerson.
//It should take two parameters:
//
//A String representing the person's name.
//A function ((String) -> String) that generates the greeting message.
//The function should print the generated greeting.
//Test the greetPerson function by:
//
//Passing a lambda function that adds "Hello" before the name.
//Passing a lambda function that adds "Welcome, dear" before the name.
//Opgave 7 - Teachers students
//Duration: 30 min
//In the following exercise one group will randomly be selected to be teachers and the other group
// will be students
//In groups of two people prepare a small 5 minute lecture. The lecture should explain the topic of
// lambda functions in Kotlin any way you like. That might be with a small slideshow or it might be with code,
// thats up to you.
//As teachers present the 5 minute lecture
//As students ask good interesting questions
//Opgave 8 - level 3
//Write a dice function that generates and returns a random number between 1-6
//Write another function that uses the dice function to roll an amount of times decided by the user
//
//The functions returns the dice rolls as a list
//Write a function that takes the dice rolls as a parameter and returns the average
//Write a function that takes the dice rolls as a paramater and returns the mean
//Write a function that takes the dice rolls as a parameter and returns how many instances of 6 was rolled
//When testing your functions it could be beneficial to instantiate a test-list with values you know.
//Opgave 7 - level 3
//From: Advent of code
//The newly-improved calibration document consists of lines of text; each line originally contained
// a specific calibration value that the Elves now need to recover. On each line, the calibration
// value can be found by combining the first digit and the last digit (in that order) to form a si
// ngle two-digit number.

}