package com.example.c9_101_a2

fun main (){
//    val schoolName = "SDGKU"
//    var myAge = 20
//
//    val myCountry = "USA"
//    var myCurrentCourse = "MDI-2"
//
//    val myBirthYear = 1985
//    var favoriteFood = "Steak"
//
//    println(schoolName)
//    println(myAge)
//
//    println(myCountry)
//    println(myCurrentCourse)
//
//    println(myBirthYear)
//    println(favoriteFood)
//
//    favoriteFood = "Chicken"
//
//    println(favoriteFood)
//
//    val city: String = "San Antonio"
//    val steps: Int = 93838
//    val isVerified: Boolean = false
//    val productPrice: Float = 19.99f
//    var rating: Double = 4.8
//
//    println(city)
//    println(steps)
//    println(isVerified)
//    println(productPrice)
//    println(rating)
//
//    val colors: List<String> = listOf("Red", "Blue", "Yellow", "Green")
//
//    val myName: String = "Wendell Richards"
//    val myCohort: String = "CH-9"
//    val isStudent: Boolean = true
//    val myHeight: Double = 68.0
//    val myFavoriteMobileApps: List<String> = listOf("Safari", "Documents", "Instagram")
//
//    println(myName)
//    println(myCohort)
//    println(isStudent)
//    println(myHeight)
//    println(myFavoriteMobileApps)
//
//
//    var job: String = "Software Engineer"
//    val kids: Int = 4
//    val shoeSize: Double = 10.5
//    var shirtSize: String = "large"
//
//    println("Hi my name is $myName, and I am a $job")
//    println("I have $kids children.")
//    println("In case you were wondering, my shoe size is $shoeSize and my shirt size is $shirtSize.")
//
//    if(myAge >= 21) {
//        println("Adult")
//    } else {
//        println("Minor")
//    }
//
//    val grade = "B"
//
//    when (grade) {
//        "A" -> println("Excellent")
//        "B" -> println("Good")
//        "C" -> println("Average")
//        else -> println("Keep improving")
//    }
//
//    for(i in 1..5){
//        println("Number: $i")
//    }
//
//    for (color in colors ) {
//        println(color)
//    }
//
//    var number: Int = 1
//
//    if (number >= 0 ) {
//        println("$number is positive")
//    } else {
//        println("$number is negative")
//    }
//
//    for (i in 1..10){
//        println("The Number: $i")
//    }
//
//    val subjects: List<String> = listOf("Math", "Science", "Language Arts", "History")
//
//    for (subject in subjects){
//        println("Subject --> $subject")
//    }
//
//    var gradePointAverage: Double = 3.0
//
//    if (gradePointAverage >= 2.0) {
//        println("Pass")
//    }else{
//        println("Fail")
//    }
//
//    when (gradePointAverage) {
//        in 3.5..4.0 -> println("A")
//        in 3.0..3.49 -> println("B")
//        in 2.5..2.99 -> println("C")
//        in 2.0..2.49 -> println("D")
//        else -> println("F")
//    }
//
//    println("Enter you monthly budget: ")
//    val budget = readLine()!!.toDouble()
//
//    println("How many days per week do you workout?")
//    val workoutDays = readLine()!!.toInt()

    println("How much is the product?")
    val productPrice = readLine()!!.toDouble()
    println("How many do you want?")
    val quantity = readLine()!!.toDouble()

    val total: Double = productPrice * quantity

    if (total > 100) {
        println("Discount applied!")
    } else {
        println("No discount applied")
    }

    println(
                "Product Price: $productPrice \n" +
                "Quantity: $quantity \n" +
                "Total: $total"
    )
}