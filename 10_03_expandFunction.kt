fun String.isPalindrome(): Boolean {
    // this는 현재 String 객체를 가르킨다. (예: "level")
    // reversed()는 String 클래스가 원래 가지고 있는 함수로, 문자열을 뒤집어 준다..
    // this == this.reversed() 는 뒤집은 문자열과 원래 문자열이 같은지 비교
    return this == this.reversed()
}

fun List<Int>.product(): Int {
    if (this.isEmpty()) { // 리스트가 비어있으면 0을 반환
        return 0
    }
    var result = 1
    for (number in this) { // this는 현재 List<Int> 객체
        result *= number // result = result * number 와 같다.
    }
    return result
}

val String.lastChar: Char
    get() = this[this.length - 1] // 문자열의 마지막 인덱스는 길이 -1



fun main() {
    val word1 = "level"
    val word2 = "hello"

    // 마치 String 클래스에 원래부터 있던 함수처럼 사용할 수 있다.
    println("'$word1'은 좌우 대칭인가? ${word1.isPalindrome()}") // true
    println("'$word2'은 좌우 대칭인가? ${word2.isPalindrome()}") // false

    val phrase = "Madam"
    // 대소문자를 무시하려면, 모두 소문자로 바꾼 후 비교할 수 있어요.
    println("'$phrase' (대소문자 무시)는 좌우 대칭인가? ${phrase.toLowerCase().isPalindrome()}")

    println("==== String 확장 함수 끝 ====")
    println("==== List<int> 확장 함수 시작 \n ====")

    val numbers1 = listOf(1, 2, 3, 4)
    val numbers2 = listOf(5, 10)
    val emptyList = listOf<Int>() // 비어있는 Int 리스트

    println("$numbers1 의 모든 요소 곱: ${numbers1.product()}") // 1 * 2 * 3 * 4 = 24
    println("$numbers2 의 모든 요소 곱: ${numbers2.product()}") // 5 * 10 = 50
    println("$emptyList 의 모든 요소 곱: ${emptyList.product()}") // 0 (우리가 정의한 대로)

    println("==== List<int> 확장 함수 끝 ==== \n ")

    println("==== 표준 라이브러리 시작 ====")

    val text = "  Hello Kotlin!  "

    // trim
    println("원본: '$text'")
    println("trim() 사용: '${text.trim()}'") // 'Hello Kotlin!'

    val numberList = listOf(1, 2, 3, 4, 5)

    // List의 filiter
    val evenNumbers = numberList.filter { it % 2 == 0 } // 'it'은 각 요소
    println("짝수만 필터링: $evenNumbers") // [2, 4]

    // List의 first() 확장 함수: 첫 번째 요소를 가져옴
    val firstElement = numberList.first()
    println("첫 번째 요소: $firstElement") // 1

    // Map의 forEach() 확장 함수: 각 키-값 쌍에 대해 반복 작업을 수행. (10 post에서 했었음)
    val studentScores = mapOf("A" to 90, "B" to 80, "C" to 70)
    studentScores.forEach { (name, score) ->
        println("$name 학생의 점수: $score")
    }

    println("==== 표준 라이브러리 끝 ==== \n ")


    println("==== 확장 프로퍼티 추가 시작 ====")

    val myName = "Kotlin"
    // 마치 String에 원래 있던 프로퍼티처럼 사용할 수 있다.
    println("'$myName'의 마지막 글자는 '${myName.lastChar}' 입니다.") // n

    val word = "apple"
    println("'$word'의 마지막 글자는 '${word.lastChar}' 입니다.") // e

    println("==== 확장 프로퍼티 추가 끝 ==== \n ")
}
