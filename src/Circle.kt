class Circle: Shape (_name = "Circle" ) {

    private var radius : Int = 0;

    fun setDimensions(_radius : Int) {
        radius = _radius;
    }


    override fun printDimensions(){
        println("radius : $radius");
    }

    override fun getArea(): Double {
        return 3.14 * (radius * radius);
    }

}
