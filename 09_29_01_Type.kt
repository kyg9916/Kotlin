fun main() {

// 1. 기본 타입

val myNumber = 10       // 10은 정수니까, myNumber는 자동으로 Int(정수) 타입이 된다.
val myDecimal = 3.14    // 3.14는 소수니까, myDecimal은 자동으로 Double(실수) 타입이 된다.
val myText = "안녕하세요" // "안녕하세요"는 글자니까, myText는 자동으로 String(문자열) 타입이 된다.
val isTrue = true       // true/false는 논리값. isTrue는 자동으로 Boolean(논리) 타입이 된다.

println("myNumber의 타입: ${myNumber::class.simpleName}")
println("myDecimal의 타입: ${myDecimal::class.simpleName}")
println("myText의 타입: ${myText::class.simpleName}")
println("isTrue의 타입: ${isTrue::class.simpleName}")

// 2. 명시적으로 타입을 지정할 수도 있다.. (자바 스타일)
val explicitInt: Int = 20
val explicitString: String = "Kotlin 짱!"
println("explicitInt의 타입: ${explicitInt::class.simpleName}")
println("explicitString의 타입: ${explicitString::class.simpleName}")

// 3. 문자열 템플릿

val name = "초록자두"
println("안녕하세요 제 이름은 ${name} 입니다.")

val apple = 5
val banana = 3

println("사과와 바나나의 합계: ${apple + banana}개")

// 4. Kotlin 은 모두 객체이기에 여러 메서드를 사용 가능

val myNumberTwo = 123
val numberAsString = myNumberTwo.toString()
println("숫자를 문자열로: $numberAsString (타입: ${numberAsString::class.simpleName})")

}