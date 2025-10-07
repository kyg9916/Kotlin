fun main() {
    // 1부터 5까지의 숫자를 하나씩 꺼내서 number 변수에 넣고, 중괄호 안의 코드를 실행
    for (number in 1..5) { // 1..5는 "1부터 5까지"라는 범위를 의미
        println("현재 숫자: $number")
    }

    println("---")

    // 배열(리스트)의 요소들을 하나씩 출력하기
    val fruits = arrayOf("사과", "바나나", "딸기") // 과일들이 담긴 리스트

    for (fruit in fruits) { // fruits 리스트에서 fruit을 하나씩 꺼내면서 반복
        println("좋아하는 과일: $fruit")
    }

    println("---")

    // 인덱스(순서)와 함께 출력하기
    for ((index, fruit) in fruits.withIndex()) { // 몇 번째인지(index)와 내용(fruit)을 함께 가져올 수 있다.
        println("${index + 1}번째 과일: $fruit") // 인덱스는 0부터 시작하므로 1을 더한다.
    }

    Exwhile_doWhile()
    rangeExpress()
    repeatIn()
}

fun Exwhile_doWhile() {
    var count = 1 // 1부터 시작
    while (count <= 5) { // count가 5보다 작거나 같은 동안 반복해
        println("While 반복 중: $count")
        count++ // count를 1 증가시켜 (count = count + 1과 같은 의미)
    }

    println("---")

    var input: String
    do { // 일단 한번은 실행해
        print("이름을 입력하세요 (종료하려면 'exit' 입력): ")
        input = readLine()!! // 사용자 입력을 받아서 input 변수에 저장
        println("입력된 이름: $input")
    } while (input != "exit") // 입력된 값이 "exit"가 아니라면 계속 반복해

    println("종료되었습니다.")
}

fun rangeExpress() {
    // 1. `..` (포함하는 범위): 시작부터 끝까지 모두 포함
    println("1부터 5까지:")
    for (i in 1..5) { // 1, 2, 3, 4, 5
        print("$i ")
    }
    println("\n---")

    // 2. `downTo` (내려가는 범위): 큰 숫자부터 작은 숫자까지
    println("5부터 1까지 거꾸로:")
    for (i in 5 downTo 1) { // 5, 4, 3, 2, 1
        print("$i ")
    }
    println("\n---")

    // 3. `step` (간격 지정): 몇 칸씩 건너뛸지
    println("1부터 10까지 2칸씩:")
    for (i in 1..10 step 2) { // 1, 3, 5, 7, 9
        print("$i ")
    }
    println("\n---")

    println("10부터 1까지 3칸씩 거꾸로:")
    for (i in 10 downTo 1 step 3) { // 10, 7, 4, 1
        print("$i ")
    }
    println("\n---")

    // 4. `until` (미만 범위): 끝 숫자를 포함하지 않음
    println("0부터 5 미만 (0..4):")
    for (i in 0 until 5) { // 0, 1, 2, 3, 4 (5는 포함 안 됨)
        print("$i ")
    }
    println("\n---")
}

fun repeatIn() {
    val numberTwo = 7

    if (numberTwo in 1..10) { // number가 1부터 10 사이에 포함되어 있는지?
        println("$numberTwo 1부터 10 사이의 숫자입니다.")
    } else {
        println("$numberTwo 1부터 10 사이의 숫자가 아닙니다.")
    }

    println("---")

    val charTwo = 'C'

    if (charTwo in 'A'..'Z') { // char가 'A'부터 'Z' 사이에 포함되어 있는지? (알파벳 대문자)
        println("$charTwo 알파벳 대문자입니다.")
    } else {
        println("$charTwo 알파벳 대문자가 아닙니다.")
    }

    println("---")

    val studentNames = listOf("철수", "영희", "민수") // 학생 이름 리스트
    val searchName = "영희"

    if (searchName in studentNames) { // searchName이 studentNames 리스트에 포함되어 있는지?
        println("$searchName 학생은 명단에 있습니다.")
    } else {
        println("$searchName 학생은 명단에 없습니다.")
    }

    println("---")

    val valueTwo = 15

    if (valueTwo !in 1..10) { // value가 1부터 10 사이에 포함되어 있지 않은지? (!은 '아니다'라는 의미)
        println("$valueTwo 1부터 10 사이의 숫자가 아닙니다.")
    }
}

