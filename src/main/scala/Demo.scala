object Demo {
  def main(args: Array[String]): Unit = {
  println("Hello World from Scala!")
  println("Addition result: " + add(5, 10))
}
  def add(a: Int, b: Int): Int = a + b
  val a=10
  val b=30
  println(a>b)
  println(a<b)
  println(a*b)
  println(a/b)
  println(a%b)

}


object Rohit {
  def main(args: Array[String]): Unit = {
    class A{
      def sum(a:Int,b:Int):Int={
        a+b
      }
    }
    class B extends A {
      println("I am class B")
    }
    val in=new B()
    println(in.sum(10,20))
  }
}


object Rohit1 {
  def main(args: Array[String]): Unit = {
    class A{
      def A(){
      println("I am parameterless function")}

      def A(a:Int):Unit={
        println("I am one parameter function")}

      def A(a:Int,b:Int):Unit={
        println("I am two parameter function")}

      def A(a:Int,b:Int,c:Int):Unit={
        println("I am three parameter function")}



    }

    val obj=new A()
    obj.A()
    obj.A(10)
    obj.A(10,20)
    obj.A(10,20,30)


  }
}



object Rohit2 {
  def main(args: Array[String]): Unit = {
    class A{
      def marry()={
        println("I want to marry Priya")
      }
    }
    class B extends A {
      override def marry()={
        //println("I want to marry Pradnya")
       var c=10+20
        println(c)
    }

  }
    val in=new B()
    in.marry()
}}



object Rohit3 {
  def main(args: Array[String]): Unit = {

    class A {
      var c=0;
      private def sum():Int={
        c=10+20
        c
      }
      def getter():Int={
      sum()
      c
      }
    }
    val obj=new A()
    print(obj.getter)
  }
  }



object Rohit4 {
  def main(args: Array[String]): Unit = {

    class A {
      var c=0;
      private def sum():Int={
        c=10+20
        c
      }
      def getter():Int={
        sum()
        c
      }
      def setter(a:Int):Int={
        c=c+a
        c
      }

    }
    val obj=new A()
    println(obj.getter)
    println(obj.setter(20))
  }
}




// Functions
object Demo1 {
  def main(args: Array[String]): Unit = {

    def display(a:Int,b:Int):Unit={
    println("Welcome to Scala")
    var c=a+b
    c }


    println(display(10,20))
  }
}


// Default returntype
object Demo2 {
  def main(args: Array[String]): Unit = {

    def sum(a:Int,b:Int)={
      println("Welcome to Scala")
      var c=a+b
      c }


    println(sum(10,20))
  }
}


// Unit returntype
object Demo3 {
  def main(args: Array[String]): Unit = {

    def sum(a:Int,b:Int):Unit={
      println("Welcome to Scala")
      var c=a+b
      c }


    println(sum(10,20))
  }
}


// Datatype returntype
object Demo4 {
  def main(args: Array[String]): Unit = {

    def sum(a:Int,b:Int):Int={
      println("Welcome to Scala")
      var c=a+b
      return c }


    println(sum(10,20))
  }
}


// Pure Function  same input==same output even if u run for 100 times
object Demo5 {
  def main(args: Array[String]): Unit = {

    def sum(a:Int,b:Int):Int={
      println("Welcome to Scala")
      var c=a+b
      println("sum of a & b is:")
      return c }

    def square(n: Int): Int = {
      println("square of n is:")
      n * n
    }

    println(sum(10,20))
    println(square(5))

  }
}


// impure Function  Has no side effects (does not modify variables, files, databases, console output, etc.)
object Demo6 {
  def main(args: Array[String]): Unit = {

    def sum(a:Int,b:Int):Int={
      println("Welcome to Scala")
      // a=a+10
    a+b}


    println(sum(10,20))
  }
}



// impure Function  Has no side effects (does not modify variables, files, databases, console output, etc.)
object Demo7 {
  def main(args: Array[String]): Unit = {
    var count = 0

    def increment(): Int = {
      count += 1
      count
    }

    def great(name: String): Unit = {
      println("Hello " + name)
    }

    def getTime(): Long = {
      System.currentTimeMillis()
    }

    println(getTime()) //
    println(getTime()) //2
    great("JP")
    println(increment()) // 1
    println(increment()) // 2
    println(increment()) // 3

  }}



// Higher order Function

object Demo8 {
  def main(args: Array[String]): Unit = {

    def sum(a:Int):Int={
      println("Welcome to Scala")
      // a=a+10
      a*2}

    def double(a:Int,f:Int=>Int):Int={
      f(a)
    }


    println(double(10,sum))
  }
}


//Higher order function
object Demo9 {

  def add(a: Int, b: Int): Int = {
    a + b
  }

  def operation(a: Int, b: Int, f: (Int, Int) => Int): Int = {
    f(a, b)
  }

  def main(args: Array[String]): Unit = {
    println(operation(10, 20, add))
  }
}



// Using Lambda Function
object Demo10 {

  def operation(a: Int, b: Int, f: (Int, Int) => Int): Int = {
    f(a, b)
  }

  def main(args: Array[String]): Unit = {

    val result = operation(
      10,
      20,
      (x, y) => x + y
    )

    println(result)
  }
}

object Demo11 {
  def main(args: Array[String]): Unit = {

  def square(x: Int): Int = {
    x * x}

    def applyFunction(n: Int,f: Int => Int): Int = {
      f(n) }


    println(applyFunction(5, square))
  }
}

object Demo12 {
  def main(args: Array[String]): Unit = {

    def bonus(sal: Double): Double = {
      sal * 0.10
    }

    def calculate(sal: Double, f: Double => Double): Double = {
      f(sal)
    }

    println(calculate(50000, bonus))
  }}



  // partially applied functions

  object Demo13 {
    def main(args: Array[String]): Unit = {

      def fun(a:Int, b:Int): Int = {
        return a + b
      }

      def fun1(a:Int, b:Int): Int = {
        return a * b
      }

      println(fun(10, 20))
    }
  }



    object Demo14 {
      def main(args: Array[String]): Unit = {


        class Node[T](var data: T, var next: Option[Node[T]] = None)

        class LinkedList[T] {

          var head: Option[Node[T]] = None

          def append(data:T): Unit = {

            val newNode = new Node(data)

            if (head.isEmpty) {
              head = Some(newNode)
            }
            else {

              var current = head

              while (current.get.next.isDefined) {
                current = current.get.next
              }

              current.get.next = Some(newNode)
            }
          }
          def display(): Unit = {
            var current = head

            while (current.isDefined) {
              print(current.get.data + " -> ")
              current = current.get.next
            }

            println("null")
          }


          def addnewnodeinbw(data: T) = {
            var b = 30
            var prev: Option[Node[T]] = None
            var newnode = new Node(data)
            var current = head

            while (current.get.next.isDefined && current.get.data != b) {
              prev = current
              current = current.get.next
            }
            val c=prev.get.next
            prev.get.next=None
            prev.get.next=Some(newnode)
            newnode.next=c
          }

        }   // <-- class ends here

        val list = new LinkedList[Int]
        list.append(10)
        list.append(20)
        list.append(30)
        list.append(40)
        list.addnewnodeinbw(100)
        list.display()
      }
    }

