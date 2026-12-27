package com.github.part2oop

import scala.annotation.tailrec

object OOBasics {

  // classes
  class Person(val name: String /*= "Jane Doe"*/, age: Int /*= 0*/) { // constructor signature
    // fields
    val allCaps = name.toUpperCase()

    // methods
    def greet(name: String): String =
      s"${this.name} says: Hi, $name"

    // signature differs
    // OVERLOADING
    def greet(): String =
      s"Hi, everyone, my name is $name"

    // aux constuctor
    def this(name: String) =
      this(name, 0)

    def this() =
      this("Jane Doe")
}

  val aPerson: Person = new Person("John", 26)
  val john = aPerson.name // class parameter != field
  val johnSayHiToDaniel = aPerson.greet("Daniel")
  val johnSaysHi = aPerson.greet()

  def main(args: Array[String]): Unit = {
    // println(johnSayHiToDaniel)

    val charlesDickens = new Writer("Charles", "Dickens", 1812)
    val charlesDickensImposter = new Writer("Charles", "Dickens", 2021)

    val novel = new Novel("Great Expectation", 1861, charlesDickens)
    val newEdition = novel.copy(1871)


    println(charlesDickens.fulllName)
    println(novel.authorAge)
    println(novel.isWrittenBy(charlesDickensImposter)) // false
    println(novel.isWrittenBy(charlesDickens)) // true

    val counter = new Counter()
    counter.print() // 0
    counter.increment().print() // 1
    counter.increment() // always returns new instances
    counter.print() // 0

    counter.increment(10).print() // 10
    counter.increment(20000).print()
  }
}

/** Exercise: imagine we're crreating a backend for a book publishing house
    Create a Novel and  Writer class.

    Writer: first name, surname, year
      - method fullname

    Novel: name, year of release, author
      - authorAge
      - isWrittenBy(author)
      - copy (new year of release) = new instance of Novel
 */

  class Writer(firstName: String, lastName: String, val yearOfBirth: Int) {
    def fulllName: String = s"$firstName $lastName"
  }

  class Novel(title: String, yearOfRelease: Int, author: Writer) {
    def authorAge: Int = yearOfRelease - author.yearOfBirth
    def isWrittenBy(author: Writer): Boolean = this.author == author
    def copy(newYear: Int): Novel = new Novel(title, newYear, author)
  }

/**
 * Exercise #2: an immutable counter class
 * - constructed with an initial count
 * - increment/decrement => NEW instance of counter
 * - increment(n)/decrement(n) => NEW instance of counter
 * - print()
 *
 * Benefits:
 * + well in distributed environments
 * + easier to read and understand code
 */

  // use parentheses for methods with no arguments - action like methods like construct/build something or println
  // don't use parentheses for accessor methods - obtaining fullName or getting the author age

  class Counter(count: Int = 0) {
    def increment(): Counter =
      new Counter(count + 1)

    def decrement(): Counter =
      if (count == 0) this
      else new Counter(count - 1)

  // @tailrec
    def increment(n: Int): Counter =
      if (n <= 0) this
      else increment().increment(n - 1) // vulnerable to SOs
    def decrement(n: Int): Counter =
      if (n <= 0) this
      else decrement().decrement(n - 1)

    def print(): Unit =
      println(s"Current count: $count")
  }