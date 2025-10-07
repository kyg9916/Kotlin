fun main() {
    var myAny: Any // Any 타입의 변수를 선언 // val을 해야하나 오류생겨서 var 로 변경

    // 1. 숫자를 Any에 담고 Int로 캐스팅
    myAny = 123
    if (myAny is Int) {
        println("myAny는 Int입니다. Smart Cast: ${myAny + 10}") // Smart Cast O
    }

    //  as 연산자 (안전하지 않은 캐스팅)
    // "확실하게 Int 타입으로 바꿔줘!"
    val intValue: Int = myAny as Int
    println("as 캐스팅된 Int 값: $intValue")

    // -------------------------------------------------------------

    // 2. 문자열을 Any에 담고 String으로 캐스팅
    myAny = "Hello Kotlin"
    val stringValue: String = myAny as String
    println("as 캐스팅된 String 값: ${stringValue.toUpperCase()}")

    // -------------------------------------------------------------

    // 3. 타입 불일치 시 as 사용 -> ClassCastException 발생!
    myAny = 123 // 이제 myAny는 Int 타입
    // val strValue: String = myAny as String // 이 줄에서 ClassCastException 발생!
    // println("강제 캐스팅된 String 값: $strValue")

    println("\n--- as? (안전한 캐스팅) 사용 ---")

    //  as? 연산자 (안전한 캐스팅)
    // "String 타입으로 바꿔봐. 바꿀 수 없으면 오류 내지 말고 null을 줘."
    val numAny: Any = 456
    val strOrNull: String? = numAny as? String // numAny는 Int이므로 String으로 바꿀 수 없음 -> null 반환
    println("숫자를 String으로 as? 캐스팅: $strOrNull") // null 출력

    val textAny: Any = "Safe Cast"
    val strOrValue: String? = textAny as? String // textAny는 String이므로 String으로 바꿀 수 있음 -> "Safe Cast" 반환
    println("문자열을 String으로 as? 캐스팅: $strOrValue") // Safe Cast 출력

    if (strOrNull == null) {
        println("strOrNull은 null입니다. 캐스팅 실패!")
    }

    val someObject: Any? = null // null 값도 캐스팅 시도 가능
    val result: String? = someObject as? String
    println("null을 String으로 as? 캐스팅: $result")

    // as는 주로 Any 타입의 객체를 특정 타입으로 변환할 때,
    // 그리고 컴파일러가 스마트 캐스트를 할 수 없는 상황(예: var 변수의 값이 변경될 가능성이 있을 때)에 사용
    val myObject: Any = Circle(3.0)
    // describeShape 함수 밖에서 Circle의 getCircumference()를 사용하려면 as로 캐스팅해야 한다.
    val circleFromObject = myObject as Circle
    println("명시적 캐스팅 후 원의 둘레: ${circleFromObject.getCircumference()}")
}