fun main() {
    // 람다 표현식 1: 두 정수를 받아서 더하는 람다
    val sumLambda: (Int, Int) -> Int = { a, b -> a + b }
    // a 와 b 를 int 값으로 받고 a + b 의 결과물을 출력

    // 람다 사용
    val result = sumLambda(10, 20) // 10과 20을 더해서 30이 나옴
    println("두 숫자의 합: $result") // 출력: 두 숫자의 합: 30

    // 람다 표현식 2: 하나의 문자열을 받아서 뒤에 "!"를 붙이는 람다
    val greetLambda: (String) -> String = { name -> "안녕, $name!" }
    println(greetLambda("코틀린")) // 출력: 안녕, 코틀린!

    println("==== 람다 표현식 끝 ==== \n")

    // 람다 표현식 (하나의 매개변수)
    val square: (Int) -> Int = { number -> number * number }
    println("5의 제곱: ${square(5)}") // 출력: 5의 제곱: 25

    // `it` 키워드 사용 (더 간결해짐)
    val squareWithIt: (Int) -> Int = { it * it } // `number` 대신 `it` 사용
    println("7의 제곱: ${squareWithIt(7)}") // 출력: 7의 제곱: 49
    // 여기서 it은 null 아님을 보장받음

    // 문자열 길이를 반환하는 람다
    val stringLength: (String) -> Int = { it.length }
    println("코틀린의 길이: ${stringLength("코틀린")}") // 출력: 코틀린의 길이: 3

    println("==== 람다 응용 ==== 끝 \n")

    fun add(a: Int, b: Int): Int {
        return a + b
    }

    // 곱셈을 수행하는 람다 (이름 없는 함수)
    val multiply = { a: Int, b: Int -> a * b }

    // 고차 함수: 두 정수와 함수를 받아서 연산을 수행
    fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
        return operation(a, b) // 받은 함수(operation)를 실행
    }

    // 고차 함수 사용 예시
    val sumResult = calculate(10, 5, ::add) // add 함수를 전달 (::는 함수 참조)
    println("덧셈 결과: $sumResult") // 출력: 덧셈 결과: 15

    val mulResult = calculate(10, 5, multiply) // multiply 람다를 전달
    println("곱셈 결과: $mulResult") // 출력: 곱셈 결과: 50

    // 람다를 직접 전달
    val subResult = calculate(10, 5, { a, b -> a - b }) // 뺄셈 람다를 직접 만듦
    println("뺄셈 결과: $subResult") // 출력: 뺄셈 결과: 5

    // 람다가 마지막 매개변수일 경우 소괄호 밖으로 빼낼 수 있음 (트레일링 람다)
    val divResult = calculate(10, 5) { a, b -> a / b }
    println("나눗셈 결과: $divResult") // 출력: 나눗셈 결과: 2

    println("==== 고차함수 사용 예시 끝 ==== \n")

    val numbers = listOf(1, 2, 3, 4, 5)

    // 10부터 시작하여 모든 숫자의 합 구하기
    val sumFromTen = numbers.fold(10) { acc, number -> acc + number }
    // 과정:
    // acc=10 (시작 값), number=1 -> 10 + 1 = 11
    // acc=11, number=2 -> 11 + 2 = 13
    // acc=13, number=3 -> 13 + 3 = 16
    // acc=16, number=4 -> 16 + 4 = 20
    // acc=20, number=5 -> 20 + 5 = 25
    println("10부터 시작한 합: $sumFromTen") // 출력: 10부터 시작한 합: 25

    // 빈 문자열에 숫자를 이어서 문자열 만들기
    val combinedString = numbers.fold("") { acc, number -> acc + "$number " }
    println("합쳐진 문자열: $combinedString") // 출력: 합쳐진 문자열: 1 2 3 4 5

    println("==== fold 예시 끝 ==== \n")
}

/*// 자바의 람다 표현식

SumFunction sumLambda = (a, b) -> a + b;
int result = sumLambda.sum(10, 20);
System.out.println("두 숫자의 합: " + result);

// 자바스크립트의 화살표함수

const sumLambda = (a, b) => a + b;
const result = sumLambda(10, 20);
console.log("두 숫자의 합:", result);

// 파이썬의 람다 표현

sum_lambda = lambda a, b: a + b
result = sum_lambda(10, 20)
print(f"두 숫자의 합: {result}")*/

