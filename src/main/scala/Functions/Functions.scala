package Functions

object Functions extends App {


  /*
    1. A greeting function (name, age) => "Hi, my name is $name and I am $age years old."
    2. Factorial function 1 * 2 * 3 * 4 .. * n
    3. A Fibonacci function
      f(1) = 1
      f(2) = 1
      f(n) = f(n - 1) + f(n - 2)
    4. Tests if a number is prime.
   */

//  val name: String = "Inigo Montoya"
//  val age: Int = 42

  def greetingFunction(name: String, age: Int ): String =
    "Hi, my name is " + name + " and I am " + age + " years old."
  println(greetingFunction("Inigo Montoya", 42))

  def tester(x: Int): Int =
    if (x <= 1) 1
    else x + tester(x - 1)

//  val factorOf: Int = 5
//  def computeFactorial(factorOf: Int): Int = { 5
//    def counter = (counter < factorOf) counter +
//    if (counter < factorOf) counter += 1
//    // def compute = if (factorOf > 1) x * (x + 1) else
//
//    def aSmallerFunction(a: Int, b: Int): Int = result * counter
//    aSmallerFunction(factorOf, factorOf - 1)
//  }
}
