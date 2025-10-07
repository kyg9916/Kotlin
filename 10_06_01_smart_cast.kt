// 도형의 기본 특성을 정의하는 인터페이스
interface Shape {
    fun calculateArea(): Double // 면적 계산
}

// 원 클래스
class Circle(val radius: Double) : Shape {
    override fun calculateArea(): Double {
        return Math.PI * radius * radius
    }
    fun getCircumference(): Double { // 원만 가지고 있는 특별한 기능
        return 2 * Math.PI * radius
    }
}

// 사각형 클래스
class Rectangle(val width: Double, val height: Double) : Shape {
    override fun calculateArea(): Double {
        return width * height
    }
    fun getPerimeter(): Double { // 사각형만 가지고 있는 특별한 기능
        return 2 * (width + height)
    }
}

fun describeShape(shape: Shape) { // 매개변수 shape는 Shape 타입으로 받습니다.
    println("\n--- 도형 정보 ---")
    println("면적: ${shape.calculateArea()}") // Shape 인터페이스의 공통 기능은 바로 사용 가능

    //  is 키워드로 타입 검사
    // shape가 Circle 타입인지 확인합니다.
    if (shape is Circle) {
        // Smart Cast (스마트 캐스트)
        // shape가 Circle 타입임이 확인되었으므로,
        // 이 if 블록 안에서는 shape를 Circle 타입처럼 사용할 수 있다.
        // 즉, Circle 클래스의 고유한 메서드인 getCircumference()를 바로 호출할 수 있다.
        println("이 도형은 원 입니다.")
        println("원의 둘레: ${shape.getCircumference()}") // 별도의 캐스팅 없이 Circle의 기능 사용
        // (shape as Circle).getCircumference() 처럼 명시적으로 캐스팅하지 않아도 됨
    }
    // shape가 Rectangle 타입인지 확인.
    else if (shape is Rectangle) {
        // shape가 Rectangle 타입임이 확인되었으므로,
        // 이 else if 블록 안에서는 shape를 Rectangle 타입처럼 사용할 수 있다.
        println("이 도형은 사각형 입니다.")
        println("사각형의 둘레: ${shape.getPerimeter()}") // 별도의 캐스팅 없이 Rectangle의 기능 사용
    }
    else {
        // Shape 인터페이스는 구현했지만, Circle이나 Rectangle이 아닌 다른 Shape 타입일 경우
        println("이 도형은 알 수 없는 종류의 도형입니다.")
    }
}

// when 표현식과 is 키워드 활용
fun describeShapeWithWhen(shape: Shape) {
    println("\n--- 도형 정보 (when 사용) ---")
    when (shape) { // shape 변수의 타입에 따라 다른 코드를 실행
        is Circle -> { // shape가 Circle 타입일 때
            println("이 도형은 원 입니다. 둘레: ${shape.getCircumference()}") // Smart Cast 적용
        }
        is Rectangle -> { // shape가 Rectangle 타입일 때
            println("이 도형은 사각형 입니다. 둘레: ${shape.getPerimeter()}") // Smart Cast 적용
        }
        else -> { // 그 외 다른 Shape 타입일 때
            println("이 도형은 알 수 없는 종류의 도형입니다.")
        }
    }
    println("면적: ${shape.calculateArea()}")
}


fun main() {
    val myCircle: Shape = Circle(5.0) // Circle 객체를 Shape 타입으로 선언
    val myRectangle: Shape = Rectangle(4.0, 6.0) // Rectangle 객체를 Shape 타입으로 선언
    val unknownShape: Shape = object : Shape { // 익명 클래스로 Shape 구현
        override fun calculateArea(): Double = 0.0
    }


    describeShape(myCircle)
    describeShape(myRectangle)
    describeShape(unknownShape)

    describeShapeWithWhen(myCircle)
    describeShapeWithWhen(myRectangle)
    describeShapeWithWhen(unknownShape)

    // 스마트 캐스트는 변수의 값이 변경될 가능성이 없는 경우에만 작동
    var changeableShape: Shape = Circle(10.0)
    if (changeableShape is Circle) {
        println("변경 가능한 원의 둘레: ${changeableShape.getCircumference()}") // Smart Cast O
    }

    changeableShape = Rectangle(1.0, 1.0) // 변수의 타입이 변경될 수 있으므로
    // if (changeableShape is Circle) { // 이 다음부터는 이전에 Circle이었던 정보는 사라짐
    //     println("${changeableShape.getCircumference()}") // 에러! Smart Cast X
    // }
}