import java.util.Scanner;

fun main(args: Array<String>){
    //initialize shapes
    var square: Shape = Square();
    var circle: Shape = Circle();
    var triangle: Shape = Triangle();
    var equilateralTriangle: Shape = EquilateralTriangle();

    //set square dimensions
    val reader = Scanner(System.`in`)
    println("Enter square length: ")
    var length:Int = reader.nextInt()
    println("Enter square height: ")
    var height:Int = reader.nextInt()
    (square as Square).setDimensions(length, height);

    //set circle dimensions
    println("Enter radius: ")
    var radius:Int = reader.nextInt();
    (circle as Circle).setDimensions(radius)

    //set triangle dimensions
    println("Enter triangle side 1: ")
    var side1:Int = reader.nextInt();
    println("Enter triangle side 2: ")
    var side2:Int = reader.nextInt();
    println("Enter triangle side 3: ")
    var side3:Int = reader.nextInt();
    (triangle as Triangle).setDimensions(side1, side2, side3);

    //set equilateral triangle dimensions
    println("Enter equilateral triangle side: ")
    var side:Int = reader.nextInt();
    (equilateralTriangle as EquilateralTriangle).setDimensions(side);

    //print square
    println("Square name: ${square.name}")
    square.printDimensions();
    println("Square area: ${square.getArea()}")


    //print circle
    println("circle name: ${circle.name}")
    circle.printDimensions()
    println("Circle area: ${circle.getArea()}")

    //print triangle
    println("triangle name: ${triangle.name}")
    triangle.printDimensions();
    println("triangle area: ${triangle.getArea()}")

    //print equilateral triangle
    println("equilateral triangle name: ${equilateralTriangle.name}")
    equilateralTriangle.printDimensions();
    println("Equilateral triangle area: ${equilateralTriangle.getArea()}")


}