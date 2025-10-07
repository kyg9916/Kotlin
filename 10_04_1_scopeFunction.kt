import classes.Person

fun main() {
    val person = Person("초록자두", 30)

    // person 객체를 가지고 여러 작업을 수행하고, 최종 결과를 반
    val description = person.run {
        // 이 블록 안에서 'this'는 person 객체를 가리킴
        // this는 생략 가능
        "이름: $name, 나이: ${age}세 입니다. ${this.age + 5}년 뒤에는 ${this.age + 5}세가 됩니다."
    }
    println(description) // 이름: 초록자두, 나이: 30세 입니다. 5년 뒤에는 35세

    // 널-세이프하게 사용할 수도..
    val nullablePerson: Person? = null
    val nullableDescription = nullablePerson?.run {
        "이름: $name, 나이: ${age}세"
    }
    println("널 가능한 사람: $nullableDescription") // 널 가능한 사람: null

    val result = run {
        println("첫 번째 작업 수행")
        val num1 = 10
        val num2 = 20
        num1 + num2 // 마지막 표현식이 result에 할당

    }
    println("최종 결과: $result") // 최종 결과: 30
    println("==== with 함수 시작 ====")
    val person2 = Person("회색자두", 25)

    // with(객체) { ... } 형태.
    // 이 블록 안에서 'this'는 person 객체.
    val introduction = with(person2) {
        println("이 객체는 $name 입니다.")
        this.age += 1 // age를 1 증가시키고
        "안녕하세요, 저는 $name 이고 ${age}세가 되었습니다." // 이 문자열이 반환
    }
    println(introduction) // 안녕하세요, 저는 Bob 이고 26세가 되었습니다.
    println("변경 후 person 객체: $person2")
    println("==== with 함수 끝 ==== \n")

    println("==== apply 함수 ==== \n")

    // Person 객체를 만들고 바로 속성들을 설정한 후, 설정된 객체를 반환
    val newPerson = Person("잿빛자두", 40).apply {
        // 이 블록 안에서 '잿빛자두'는 Person("잿빛자두", 40) 객체를 가리킴
        println("apply 블록 안에서 초기 설정 중...")
        age = 41 // 나이를 41로 설정 (this.age = 41)
        name = "초록자두" // 이름을 초록자두 변경 (this.name = "초록자두")
        // 블록의 마지막 표현식은 중요하지 않음 항상 this (객체 자신)를 반환
    }

    println("생성 및 설정된 사람: $newPerson")

    // 여러 줄에 걸쳐 객체를 초기화할 때 유용
    val textView = TextView().apply {
        text = "안녕하세요"
        textSize = 16f
        textColor = "Black"
        isClickable = true
    }
    println("설정된 텍스트 뷰: $textView")

    println("==== apply 함수 끝 ==== \n")

    println("==== also 함수 ====")

// Person 객체를 만들고, 부가적인 작업을 수행한 후 객체 자체를 반환
    val modifiedPerson = Person("흰자두", 50).apply {
        age = 51 // apply는 this로 객체 속성을 변경
    }.also {
        // also는 it으로 객체를 참조하며 부가 작업을 수행
        // 객체 자체를 변경하는 것보다는 부가적인 행동(로그 출력 등)을 할 때 주로 사용
        println("also 블록: $it 객체가 변경되었습니다. 새로운 나이: ${it.age}") // it은 Person 객체를 가리킨다
    }.also {
        println("또 다른 also 블록: 현재 이름은 ${it.name}입니다.")
    }

    println("최종 변경된 사람: $modifiedPerson")

    val numbers = mutableListOf(1, 2, 3)
    val doubledNumbers = numbers.also {
        println("원본 리스트: $it") // 원본 리스트: [1, 2, 3]
    }.map { it * 2 }

    println("두 배로 만든 숫자 리스트: $doubledNumbers") // 두 배로 만든 숫자 리스트: [2, 4, 6]
    println("원본 리스트 (also 이후 변경 가능): $numbers") // 원본 리스트 (also 이후 변경 가능): [1, 2, 3]

    println("==== also 함수 끝 ==== \n")

}

data class Person(var name: String, var age: Int)
data class TextView(var text: String = "", var textSize: Float = 14f, var textColor: String = "Gray", var isClickable: Boolean = false)