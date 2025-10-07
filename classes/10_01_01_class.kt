package classes

// 가장 기본적인 클래스 선언
class Car {
    // 속성이나 메서드 정의
}

// 속성(프로퍼티)을 가진 클래스
class Dog {
    var name: String = "버디" // 강아지 이름 // 키워드 + 변수: 타입값 = "값"
    var breed: String = "골든 리트리버" // 견종
}

// 주 생성자로 속성 초기화
class Person(var name: String, var age: Int) { // name과 age를 받아서 Person 객체
    // 클래스 본문은 비어있어도 됨
}

// constructor 키워드를 명시적으로 사용할 수도 있지만 보통 생략한다.
class Book constructor(val title: String, val author: String) {

}

class Product(val name: String, var price: Double) {
    val id: String // id는 생성 시점에 고유하게 할당될 예정

    init {
        // 객체가 생성될 때 가장 먼저 실행되는 블록
        println("상품 '$name'이(가) 생성되기 시작")
        // id를 생성하는 로직 (예: 고유한 문자열 생성)
        id = generateProductId(name) // id 초기화
        println("상품 '$name'의 ID는 '$id'입니다.")
    }

    // 보조적인 함수 (클래스 내부에서만 사용 가능하다고 가정)
    private fun generateProductId(productName: String): String {
        return "${productName.take(3).toUpperCase()}-${(0..999).random()}"
    }

    // 추가적인 초기화 작업
    init {
        // 여러 개의 init 블록을 가질 수 있으며, 선언된 순서대로 실행
        if (price < 0) {
            println("경고: 상품 가격이 음수입니다. 가격을 0으로 설정합니다.")
            price = 0.0 // 가격이 음수면 0으로 설정
        }
    }
}

class PersonWithOptionalAge(val name: String, var age: Int = 0) { // 주 생성자: name 필수, age는 기본값 0

    // 보조 생성자 1: 이름만 받아서 객체 생성
    // this(name, 0) : 주 생성자를 호출하여 name과 기본 age 0을 전달
    constructor(name: String) : this(name, 0) {
        println("보조 생성자 1 (이름만) 호출: $name")
    }

    // 보조 생성자 2: 이름과 나이를 문자열로 받아서 객체 생성 (예시를 위해)
    constructor(name: String, ageString: String) : this(name, ageString.toIntOrNull() ?: 0) {
        println("보조 생성자 2 (이름, 문자열 나이) 호출: $name, $ageString")
    }

    init {
        println("주 생성자 또는 보조 생성자 호출 후 init 블록 실행: $name, $age")
    }

    fun introduce() {
        println("안녕하세요, 저는 ${name}이고 ${age}살입니다.")
    }
}

class Point(val x: Int, val y: Int) {

    // toString() 오버라이딩: 객체를 보기 좋은 문자열로 표현
    override fun toString(): String {
        return "Point(x=$x, y=$y)" // "Point(x=1, y=2)"와 같이 출력
    }

    // equals() 오버라이딩: 두 Point 객체가 논리적으로 같은지 비교
    override fun equals(other: Any?): Boolean {
        // 1. 같은 객체인지 확인
        if (this === other) return true
        // 2. 다른 타입인지 확인 (null 포함)
        if (other !is Point) return false
        // 3. 속성 값들이 같은지 비교
        return x == other.x && y == other.y
    }

    // equals()를 오버라이딩했다면 hashCode()도 반드시 오버라이딩해야 함
    override fun hashCode(): Int {
        var result = x
        result = 31 * result + y // x와 y를 조합하여 고유한 해시 코드 생성
        return result
    }
}

fun main() {
    // Car 클래스의 '객체' (붕어빵) 만들기
    val myCar = Car()
    println("새로운 차가 생성: $myCar") // myCar는 Car 클래스의 인스턴스(객체)입니다.

    // Dog 클래스의 객체 만들기
    val happyDog = Dog()
    println("강아지 이름: ${happyDog.name}, 견종: ${happyDog.breed}")

    // 속성 변경도 가능
    happyDog.name = "맥스"
    println("새로운 강아지 이름: ${happyDog.name}")

    println("--- 기본 클래스 --- 끝")

    println("--- 생성자 ---")
    val person1 = Person("초록자두", 38) // Person 객체 생성
    val person2 = Person("캬루", 14)

    println("사람1 이름: ${person1.name}, 나이: ${person1.age}")
    println("사람2 이름: ${person2.name}, 나이: ${person2.age}")

    val myBook = Book("해리포터", "J.K 롤링")
    println("책 제목: ${myBook.title}, 저자: ${myBook.author}")
    println("--- 생성자 끝---")
    println("--- init ---")

    val item1 = Product("Laptop", 1200.0)
    println("생성된 상품: ${item1.name}, 가격: ${item1.price}, ID: ${item1.id}")

    val item2 = Product("Mouse", -10.0) // 음수 가격으로 생성
    println("생성된 상품: ${item2.name}, 가격: ${item2.price}, ID: ${item2.id}")

    println("--- init 끝 ---")
    println("--- 주 생성자와 보조 생성자 ")
    val p1 = PersonWithOptionalAge("철수", 15) // 주 생성자 호출
    p1.introduce()

    val p2 = PersonWithOptionalAge("영희") // 보조 생성자 1 호출 (나이 기본값 0)
    p2.introduce()

    val p3 = PersonWithOptionalAge("민수", "20") // 보조 생성자 2 호출 (문자열 나이)
    p3.introduce()

    val p4 = PersonWithOptionalAge("지혜", "스무살") // 잘못된 나이 문자열 -> 0으로 처리
    p4.introduce()
    println("--- 주 생성자와 보조 생성자 끝 ")

    println("--- 오버라이딩 ---")

    val pp1 = Point(1, 2)
    val pp2 = Point(1, 2)
    val pp3 = Point(3, 4)

    println("pp1: $pp1") // toString()이 호출되어 "Point(x=1, y=2)" 출력

    // equals() 비교
    println("pp1 == pp2: ${pp1 == pp2}") // true (우리가 오버라이딩한 equals()에 의해)
    println("pp1.equals(pp2): ${pp1.equals(pp2)}") // true (위와 동일)
    println("pp1 == pp3: ${pp1 == pp3}") // false

    // === 연산자는 객체 참조(메모리 주소)가 같은지 비교 (기본 equals() 동작과 유사)
    println("pp1 === pp2: ${pp1 === pp2}") // false (다른 객체이므로)

    // Set에 객체를 저장할 때 hashCode()가 중요
    val pointSet = mutableSetOf<Point>()
    pointSet.add(pp1)
    pointSet.add(pp2) // pp1과 pp2는 equals()가 같으므로 Set에는 하나의 Point(1,2)만 저장
    pointSet.add(pp3)

    println("Set에 저장된 Point 객체 수: ${pointSet.size}") // 2 (pp1, pp3)
    println("Set: $pointSet") // [Point(x=1, y=2), Point(x=3, y=4)]

    println("--- 오버라이딩 끝---")

}