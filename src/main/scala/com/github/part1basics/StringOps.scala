package com.github.part1basics

object StringOps {
  val aString: String = "The quick brown fox jumped over the lazy dogs"

  // string functions
  val secondChar = aString.charAt(1)
  val firstWord = aString.substring(0, 5) // "Hello"
  val words = aString.split(" ") // Array ("The",  "quick",  "brown", "fox", "jumped", "over", "the", "lazy", "dogs")
  val startsWithHello = aString.startsWith("The") // true
  val allDashes = aString.replace(' ', '-')
  val allUppercase = aString.toUpperCase() // also toLowerCase()
  val nChars = aString.length

  // other functions
  val reversed = aString.reverse
  val aBunchOfChars = aString.take(10)

  // parse to numeric
  val numberAsString = "2"
  val number = numberAsString.toInt

  // interpolation
  val name = "String"
  val age = 12
  val greeting = "Hello, I'm " + name + " and I am " + age + "years old."
  val greeting_v2 = s"Hello, I'm $name and I'm $age years old."
  val greeting_v3 = s"Hello, I'm $name and I'm ${age + 1} years old."

  // f-interpolation
  val speed = 1.2f
  val myth = f"$name can eat $speed%2.2f burgers per minute."

  // raw-interpolation
  val escapes = "This is a \n newline"
  val escapes_v2 = raw"This is a \n newline"


  def main(args: Array[String]): Unit = {
    println(myth)
  }
}
