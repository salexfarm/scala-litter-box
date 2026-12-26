package com.github.part1basics

object ValuesAndTypes {
  def main(args: Array[String]): Unit = {
    // values
    val meaningOfLife: Int = 42 // const in meaningOfLife = 42

    // reassigning is not allowed
    // meaningOfLife = 45

    // type inference
    val onInteger = 67 // : Int is optional

    // common types
    val aBoolean: Boolean = false
    val aChar: Char = 'a'
    val anInt: Int = 5 // 4 bytes
    val aShort: Short = 2016 // 2 bytes
    val aLong: Long = 24928819628L // 8 bytes
    val aFloat: Float = 2.4f // 4 bytes
    val aDouble: Double = 3.14 // 8 bytes

    // string
    val aString: String = "Scala"

  }
}
