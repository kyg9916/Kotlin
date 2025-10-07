// 09_29_02_Function.kt

fun HiGreenPlum() { // 1. 인사하기
    println("안녕 나는 초록자두야!") // 그냥 인사만 해요.
}

fun HiGreenPlumTwo(name : String) { // 2. 이름을 넣어 인사하기
    println("안녕? 내 이름은 $name 이야!") // 그냥 인사만 해요.
}

fun sum(a : Int, b : Int): Int{ // 3. 더하기
    val sumresult = a + b
    return sumresult
}

fun orderCoffee(menu: String, size: String = "Grande", sugar: Boolean = false) { // 여기서 기본값을 설정 // 커피만들기
    println("주문: ${size} 사이즈의 $menu 커피 (설탕 ${if (sugar) "추가" else "제외"})")
}

fun calculateRectangleArea(width: Int, height: Int): Int { // 4. 사각형의 넓이 구하기
    return width * height
}

fun HiGreenPlumThree(): String = "안녕 나는 초록자두야!"

fun main() {

    // 1. 인사하기

    HiGreenPlum()
    HiGreenPlumTwo("초록자두")
    HiGreenPlumTwo("빨간자두")

    // 2. 더하기

    val return1 = sum(5, 3)
    println("5 + 3 = $return1") // 8

    // 3. 커피만들기

    // 모든 인자를 다 줄 때
    orderCoffee("아메리카노", "Tall", true) // Tall 사이즈 아메리카노, 설탕 추가

    // size와 sugar에 기본값이 적용될 때
    orderCoffee("라떼") // Grande 사이즈 라떼, 설탕 제외 (기본값)
    orderCoffee("카푸치노", "Small") // Small 사이즈 카푸치노, 설탕 제외 (sugar는 기본값)
    orderCoffee("콜드브루", sugar = true) // Grande 사이즈 콜드브루, 설탕 추가 (size는 기본값)
    // 자세히 보면 순서대로 작성됨을 알 수 있음.
    // 파라미터의 값이 menu: String, size: String = "Grande", sugar: Boolean = false 니까.
    // 기본값이 있는 함수와 함께 사용
    orderCoffee(menu = "아이스티", size = "Small", sugar = true) // 모든 인자에 이름 붙여 전달
    orderCoffee(sugar = true, menu = "에스프레소") // 순서를 바꿔도 문제 없음 (size는 기본값)

    // 4. 사각형 넓이 구하기

    // 일반적인 호출 (순서대로 값 전달)
    val area1 = calculateRectangleArea(10, 5) // width = 10, height = 5
    println("첫 번째 사각형 넓이: $area1")

    // 이름 있는 인자를 사용한 호출
    val area2 = calculateRectangleArea(height = 5, width = 10) // 이름을 명시하여 순서가 바뀌어도 OK!
    println("두 번째 사각형 넓이: $area2")

    // 단일 표현식 함수
    println(HiGreenPlumThree())


}