package com.github.part1basics

import scala.annotation.tailrec

object DefaultArgs {

  @tailrec
  def sumUntilTailRec(x: Int, accumulator: Int = 0): Int =
    if (x <= 0) accumulator
    else sumUntilTailRec(x - 1, accumulator + x)

  val sumUntil100 = sumUntilTailRec(100) // additional arg passed automatically

  // when you use a function most of the time with the same value = default arguments
  def savePicture(dirPath: String, name: String, format: String = "jpg", width: Int = 1920, height: Int = 1080): Unit =
    println("Saving picture in format " + format + " in path " + dirPath)

  def main(args: Array[String]): Unit = {
    // default args are injected
    savePicture("/users/stephen/photos", "myphoto")
    // pass explicit different values for default args
    savePicture("/users/stephen/photos", "myphoto", "png")
    //pass values after the default argument
    savePicture("/users/stephen/photos", "myphoto", width = 800, height = 600)
    // naming arguments allow passing in a different order
    savePicture("/users/stephen/photos", "myphoto", width = 600, height = 800)
  }
}
