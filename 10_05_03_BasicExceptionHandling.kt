fun main() {
    println("숫자 나누기 프로그램")
    print("첫 번째 숫자를 입력하세요: ")
    val num1Str = readLine() // 사용자에게 첫 번째 숫자 입력 받기
    print("두 번째 숫자를 입력하세요: ")
    val num2Str = readLine() // 사용자에게 두 번째 숫자 입력 받기

    var result = 0.0 // 나눗셈 결과를 저장할 변수

    // try 블록
    try {
        // 입력받은 문자열을 숫자로 변환
        // 만약 숫자가 아닌 문자(예: "abc")를 입력하면 NumberFormatException이 발생
        val num1 = num1Str?.toInt() ?: 0 // num1Str이 null이면 0으로 처리
        val num2 = num2Str?.toInt() ?: 0 // num2Str이 null이면 0으로 처리

        // 0으로 나누는 경우 ArithmeticException이 발생
        result = num1.toDouble() / num2.toDouble()

        println("나눗셈 결과: $result")

    }
    // catch 블록: try 블록에서 발생한 예외를 여기서 '잡아서' 처리
    // () 안에는 어떤 종류의 예외를 잡을지 쓰고, 'e'는 그 예외 객체를 가리키는 이름
    catch (e: NumberFormatException) { // 숫자로 바꿀 수 없는 문자열이 입력되었을 때
        println("오류: 잘못된 형식의 숫자가 입력되었습니다. 입력값을 확인해주세요.")
        // 예외 객체 'e'를 사용해서 예외의 상세 정보를 출력
        println("오류 메시지: ${e.message}")
        e.printStackTrace() // 예외가 어디서 발생했는지 자세히 출력 (개발자용)
    }
    catch (e: ArithmeticException) { // 0으로 나누려 했을 때
        println("오류: 0으로 나눌 수 없습니다. 두 번째 숫자를 확인해주세요.")
        println("오류 메시지: ${e.message}")
    }
    catch (e: Exception) { // 위에서 잡지 못한 그 외 모든 예외들
        println("알 수 없는 오류가 발생했습니다: ${e.message}")
    }
    // 🔑 finally 블록: try 블록 안의 코드가 정상적으로 실행되든,
    // catch 블록에서 예외가 처리되든, 무조건 마지막에 실행되는 코드
    finally {
        println("프로그램을 종료합니다. 이용해주셔서 감사합니다.")
    }

}