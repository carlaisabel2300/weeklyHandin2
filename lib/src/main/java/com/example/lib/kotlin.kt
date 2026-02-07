package com.example.lib

fun main() {
    //opgave 1
    exercise1()

    //opgave 2
    exercise2()

    //opgave 3
    exercise3()

    //opgave 4
    exercise4()
}


//1. Employee class og beregning af yearly salary
//Create a class called Employee that includes three pieces of information as instance variables
//A first name
//A last name
//A monthly salary
//Your class should have a constructor that initializes the three instance variables.
//If the monthly salary is not positive, set it to 0.0.
//Create two Employee objects and display each object’s yearly salary.
//Then give each Employee a 10% raise and display each Employee’s yearly salary again.
fun exercise1() {

    //employees
    val emp1 = employee("Lina", "Rafn", 3550.75)
    val emp2 = employee("Harry", "Potter", 5750.25)

    //beregn og print årsløn
    println("${emp1.firstName} ${emp1.lastName} yearly salary: ${emp1.yearlySalary()}")
    println("${emp2.firstName} ${emp2.lastName} yearly salary: ${emp2.yearlySalary()}")

    //giv 10% lønstigning
    emp1.giveEmployeeRaise(10.0)
    emp2.giveEmployeeRaise(10.0)

    //print årsløn efter lønstigning
    println("${emp1.firstName} ${emp1.lastName} yearly salary: ${emp1.yearlySalary()}")
    println("${emp2.firstName} ${emp2.lastName} yearly salary: ${emp2.yearlySalary()}")
}

//employee class
class employee(
    val firstName: String,
    val lastName: String,
    monthlySalary: Double
) {
    var monthlySalary: Double = if (monthlySalary > 0) monthlySalary else 0.0

    fun yearlySalary(): Double {
        return monthlySalary * 12
    }

    fun giveEmployeeRaise(percent: Double) {
        monthlySalary += monthlySalary * percent / 100
    }
}


//2. computer, laptop og smartphone
//Create a new class called Computer. Before you add any more code, know that you will need to add two additional classes: Laptop and SmartPhone
//For a parent class add 3 properties, 2 methods, and a constructor.
//For a child class add at least 1 additional property and 1 additional method.
//In the main method create a Laptop and a SmartPhone
fun exercise2() {
    val laptop1 = laptop("Samsung", "WHAG22", 1845.34, 12)
    val smartPhone1 = smartPhone("Apple", "iPhone X", 1200.99, "123345")

    //laptop: tænd, check batteri, sluk
    laptop1.powerOn()
    laptop1.battery()
    laptop1.powerOff()

    println()

    //smartPhone: tænd, lav opkald, sluk
    smartPhone1.powerOn()
    smartPhone1.makeCall()
    smartPhone1.powerOff()
}

//computer- parent class
open class computer(
    val brand: String,
    val model: String,
    val price: Double
) {
    fun powerOn() {
        println("$brand $model is powering on.")
    }

    fun powerOff() {
        println("$brand $model is shutting down.")
    }
}

//laptop- child class
class laptop(
    brand: String,
    model: String,
    price: Double,
    val batteryLife: Int
) : computer(brand, model, price) {
    fun battery() {
        println("this laptop has got $batteryLife hours of left of battery")
    }
}

//smartphone- childe class
class smartPhone(
    brand: String,
    model: String,
    price: Double,
    val phoneNumber: String
) : computer(brand, model, price) {
    fun makeCall() {
        println("phonenumber $phoneNumber is calling using a $brand $model")
    }
}


//3. Product med childclasses shoe, tshirt, book
//Create a base class Product with attributes like name, price, and quantity and a function identifyProductCategory. Subclass it to create specific product types like Shoe, T-shirt, and Book. Override the function such that:
//The shoe outputs "I am a shoe" .
//The T-shirt outputs "I am a T-shirt"
//The book outputs "I am a book"
fun exercise3() {
    val shoe = shoe("Nike Air Force 1", 999.99, 36)
    val tshirt = tShirt("White Basic Tee", 59.50, 120)
    val book = book("Kvinden i Buret", 249.99, 3)

    shoe.identifyProductCategory()
    tshirt.identifyProductCategory()
    book.identifyProductCategory()
}

//roduct- parent class
open class Product(
    val name: String,
    val price: Double,
    val quantity: Int
) {
    open fun identifyProductCategory() {
        println("I am a x")
    }
}

//shoe- childclass
class shoe(name: String, price: Double, quantity: Int) : Product(name, price, quantity) {
    override fun identifyProductCategory() {
        println("I am a shoe")
    }
}

//thsirt- child classs
class tShirt(name: String, price: Double, quantity: Int) : Product(name, price, quantity) {
    override fun identifyProductCategory() {
        println("I am a T-shirt")
    }
}

//book- child class
class book(name: String, price: Double, quantity: Int) : Product(name, price, quantity) {
    override fun identifyProductCategory() {
        println("I am a book")
    }
}


//4. shape med circle og triangle
//Get an LLM (ChatGPT, Deepseek, etc) to solve the following exercise two times. One as a junior developer, one as a senior developer.
//Describe the differences in the the two solutions. What solution do you prefer? Are there concepts you dont understand. If so learn them and explain them.
//Create 2 classes Circle & Triangle with a parent class: Shape.
//Every shape has two attributes
//
//color
//isTransparent
//Furthermore every class has private attributes to calculate perimeter and area for each shape.
//E.g. a Rectangle has the attributes: height, width, color & isTransparent
//
//The attributes are set in the constructor
//The 2 classes all overrides the following abstract methods from their parent class:
//
//calculatePermeter
//calculateArea
//The functions will return the permeter or area of the shape.
//4. Shape med Circle og Triangle
//Her løses opgaven to gange: én gang som junior developer (simpel løsning),
//og én gang som senior developer (med validering og bedre OOP design)

fun exercise4() {
    println("=== Junior Developer Solution ===")
    juniorSolution()

    println("=== Senior Developer Solution ===")
    seniorSolution()
}


//===========================================
// Junior Developer Solution
//===========================================
fun juniorSolution() {
    //instantier shapes
    val circle = JuniorCircle(5.0, "Red", false)
    val triangle = JuniorTriangle(3.0, 4.0, 3.0, 4.0, "Blue", true)

    //beregn perimeter og area
    println("Circle perimeter: ${circle.calculatePerimeter()}")
    println("Circle area: ${circle.calculateArea()}")

    println("Triangle perimeter: ${triangle.calculatePerimeter()}")
    println("Triangle area: ${triangle.calculateArea()}")
}

//Parent abstract class for junior solution
abstract class JuniorShape(
    val color: String,
    val isTransparent: Boolean
) {
    abstract fun calculatePerimeter(): Double
    abstract fun calculateArea(): Double
}

//Circle klasse - junior
class JuniorCircle(
    private val radius: Double,
    color: String,
    isTransparent: Boolean
) : JuniorShape(color, isTransparent) {

    override fun calculatePerimeter(): Double {
        return 2 * Math.PI * radius
    }

    override fun calculateArea(): Double {
        return Math.PI * radius * radius
    }
}

//Triangle klasse - junior
class JuniorTriangle(
    private val base: Double,
    private val height: Double,
    private val sideA: Double,
    private val sideB: Double,
    color: String,
    isTransparent: Boolean
) : JuniorShape(color, isTransparent) {

    override fun calculatePerimeter(): Double {
        return base + sideA + sideB
    }

    override fun calculateArea(): Double {
        return (base * height) / 2
    }
}

// Senior Developer Solution

fun seniorSolution() {
    //instantier shapes med validering
    val circle = SeniorCircle(5.0, "Red", false)
    val triangle = SeniorTriangle(3.0, 4.0, 3.0, 4.0, "Blue", true)

    //beregn perimeter og area
    println("Circle perimeter: ${circle.calculatePerimeter()}")
    println("Circle area: ${circle.calculateArea()}")

    println("Triangle perimeter: ${triangle.calculatePerimeter()}")
    println("Triangle area: ${triangle.calculateArea()}")
}

//Parent abstract class for senior solution
abstract class SeniorShape(
    val color: String,
    val isTransparent: Boolean
) {
    abstract fun calculatePerimeter(): Double
    abstract fun calculateArea(): Double
}

//Circle klasse - senior med validering
class SeniorCircle(
    private val radius: Double,
    color: String,
    isTransparent: Boolean
) : SeniorShape(color, isTransparent) {

    //init block tjekker at radius er positiv
    init {
        require(radius > 0) { "Radius must be greater than 0" }
    }

    override fun calculatePerimeter(): Double = 2 * Math.PI * radius
    override fun calculateArea(): Double = Math.PI * radius * radius
}

//Triangle klasse - senior med validering
class SeniorTriangle(
    private val base: Double,
    private val height: Double,
    private val sideA: Double,
    private val sideB: Double,
    color: String,
    isTransparent: Boolean
) : SeniorShape(color, isTransparent) {

    //init block tjekker alle sider er positive
    init {
        require(base > 0 && height > 0 && sideA > 0 && sideB > 0) {
            "All sides must be greater than 0"
        }
    }

    override fun calculatePerimeter(): Double = base + sideA + sideB
    override fun calculateArea(): Double = (base * height) / 2
}


//noter til opgave 4
//