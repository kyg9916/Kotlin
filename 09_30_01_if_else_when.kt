// 1. 기본적인 if 문

fun main() {
    val age = 15 // 내 나이

    if (age >= 20) { // 만약 내 나이가 20살 이상이라면
        println("당신은 성인입니다.") // 이 메시지를 출력해
    } else { // 그게 아니라면 (20살 미만이라면)
        println("당신은 아직 미성년자입니다.") // 이 메시지를 출력해
    }

    println("---")

    val temperature = 25 // 현재 온도

    if (temperature > 30) { // 만약 온도가 30도 초과라면
        println("너무 더워요! 에어컨을 켜세요.")
    } else if (temperature < 10) { // 그게 아니고 만약 온도가 10도 미만이라면
        println("너무 추워요! 히터를 켜세요.")
    } else { // 위의 두 조건 모두 아니라면 (10도 이상 30도 이하라면)
        println("날씨가 쾌적하네요.")
    }

    println("---2. 표현식으로서의 if:if 문 ---")
    checkGrade()
    println("---2. 표현식으로서의 if:if 끝 ---")
    println("---3. when ---")
    day()
    println("---3. when end ---")
    println("---4. scorewhen 시작 ---")
    scorewhen()
    println("---4. scorewhen 끝 ---")
    println("---5. 인자 없이 생성하기 시작 ---")
    between()
    println("---5. 인자 없이 생성하기 시작 끝 ---")
    println("---6. 6. == 와 === 비교 시작 ---")
    Exequals()
    println("---6. 6. == 와 === 비교 끝 ---")
}

// 2. 표현식으로서의 if:if 문

fun checkGrade() {
    val score = 85
    val grade = if (score >= 90) {
        "A"
    } else if (score >= 80) {
        "B"
    } else {
        "C"
    }

    println("내 학점은 ${grade}입니다.")
}

// 3. when 기본

fun day() {
    val dayOfWeek = 3 // 오늘의 요일 (1:월, 2:화, ..., 7:일)

    when (dayOfWeek) {
        1 -> println("월요일입니다.") // dayOfWeek가 1이면 "월요일입니다." 출력
        2 -> println("화요일입니다.")
        3 -> println("수요일입니다.")
        4 -> println("목요일입니다.")
        5 -> println("금요일입니다.")
        6 -> println("토요일입니다.")
        7 -> println("일요일입니다.")
        else -> println("잘못된 요일 번호입니다.") // 위의 어떤 조건도 맞지 않으면
    }

    println("---")

    // when 문도 표현식으로 사용 가능!
    val dayName = when (dayOfWeek) {
        1 -> "월요일"
        2 -> "화요일"
        3 -> "수요일"
        4 -> "목요일"
        5 -> "금요일"
        6 -> "토요일"
        7 -> "일요일"
        else -> "알 수 없음"
    }
    println("오늘은 $dayName 입니다.")
}

// 4. when 문 응용

fun scorewhen() {
    val score = 92

    when (score) {
        90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100 -> println("정말 잘했어요! A+입니다.") // 여러 값을 콤마로 구분
        in 80..89 -> println("잘했어요! B입니다.") // 80부터 89까지의 범위 (점수 >= 80 && 점수 <= 89)
        !in 0..100 -> println("점수가 올바르지 않습니다.") // 0부터 100 범위에 속하지 않으면
        else -> println("노력합시다.")
    }

    println("---")

    val obj: Any = "Hello" // Any는 Kotlin의 모든 타입의 부모 타입이라고 생각

    when (obj) {
        1 -> println("정수 1입니다.")
        "Hello" -> println("문자열 Hello입니다.")
        is Long -> println("Long 타입의 숫자입니다.") // obj의 타입이 Long인지 확인
        !is String -> println("String 타입이 아닙니다.") // obj의 타입이 String이 아닌지 확인
        else -> println("알 수 없는 타입입니다.")
    }
}

// 5. 인자 없이 사용하기

fun between() {
    val x = 10
    val y = 5

    when { // 여기 괄호 안에 아무것도 안 넣고, 아래에서 바로 조건을 쓰기.
        x > y -> println("x가 y보다 큽니다.")
        x < y -> println("y가 x보다 큽니다.")
        else -> println("x와 y는 같습니다.")
    }
}

// 6. == 와 === 비교

fun Exequals() {
    val num1 = 10
    val num2 = 10
    val num3 = 20

    println("num1 == num2: ${num1 == num2}") // 값이 같은지? (10 == 10) -> true
    println("num1 == num3: ${num1 == num3}") // 값이 같은지? (10 == 20) -> false

    println("---")

    // 문자열 비교 (Kotlin에서는 문자열도 ==로 값 비교를 한다.)
    val str1 = "Hello"
    val str2 = "Hello"
    val str3 = String("Hello".toCharArray()) // 새로운 String 객체를 만듦 (내용은 같지만 다른 객체)

    println("str1 == str2: ${str1 == str2}") // 값이 같은지? ("Hello" == "Hello") -> true
    println("str1 == str3: ${str1 == str3}") // 값이 같은지? ("Hello" == "Hello") -> true (값은 같음)

    println("---")

    // 참조 비교 (===)
    println("str1 === str2: ${str1 === str2}") // 같은 객체를 가리키는지? -> true (Kotlin은 같은 문자열 리터럴을 재사용함)
    println("str1 === str3: ${str1 === str3}") // 같은 객체를 가리키는지? -> false (str3는 새로운 객체)

    val list1 = listOf(1, 2, 3)
    val list2 = listOf(1, 2, 3)
    val list3 = list1 // list3는 list1과 같은 객체를 가리킴

    println("list1 == list2: ${list1 == list2}") // 값이 같은지? -> true (두 리스트의 요소들이 같음)
    println("list1 === list2: ${list1 === list2}") // 같은 객체를 가리키는지? -> false (서로 다른 리스트 객체)
    println("list1 === list3: ${list1 === list3}") // 같은 객체를 가리키는지? -> true (list3는 list1과 같은 객체)
}

