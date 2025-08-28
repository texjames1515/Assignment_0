import kotlin.math.sqrt

class EquilateralTriangle : Triangle(_name = "EquilateralTriangle") {

    private var side : Int = 0;


    fun setDimensions(_side : Int) {
        super.setDimensions(
            _side,
            _side2 = _side,
            _side3 = _side,
        )
    }



}