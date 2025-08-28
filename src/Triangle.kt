import kotlin.math.sqrt

open class Triangle(_name: String = "Triangle" ): Shape (_name) {

    private var side1 : Int = 0;
    private var side2 : Int = 0;
    private var side3 : Int = 0;

    private var total : Int = 0;
    private var s : Double = 0.0;

    fun setDimensions(_side1 : Int, _side2 : Int, _side3 : Int) {
        side1 = _side1;
        side2 = _side2;
        side3 = _side3;
        total = side1 + side2 + side3;
        s = total.toDouble()/2;
    }


    override fun printDimensions(){
        println("side1: $side1 side2: $side2 side3: $side3")
    }

    override fun getArea(): Double {
        return sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }

}