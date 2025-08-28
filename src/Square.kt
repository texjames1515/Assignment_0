class Square : Shape (_name = "Square" ) {

    private var length : Int = 0;
    private var height : Int = 0;

    fun setDimensions(_length : Int, _height : Int) {
        length = _length;
        height = _height;
    }


    override fun printDimensions(){
        println("length: $length Height: $height")
    }

    override fun getArea(): Double {
        return length.toDouble() * height.toDouble();
    }

}