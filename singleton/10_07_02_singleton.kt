// 10_07_02_singleton

class User {
    var name: String
    var age: Int

    // 생성자: User 객체를 만들 때 이름과 나이를 받는다.
    constructor(name: String, age: Int) {
        this.name = name
        this.age = age
        // companion object의 totalUsersCount를 1 증가
        // User.totalUsersCount 처럼 클래스 이름으로 바로 접근
        totalUsersCount++
    }

    // 'companion object' 블록
    // 이 안에 있는 것들은 User 클래스 이름으로 바로 접근
    companion object {
        // 모든 User 객체가 공유하는 변수.
        // 지금까지 몇 명의 User가 만들어졌는지 세는 용도.
        var totalUsersCount: Int = 0

        // User 객체를 만들어주는 특별한 함수 (팩토리 메서드).
        // createAdultUser(name: String) 처럼 User.createAdultUser(name)으로 사용
        fun createAdultUser(name: String): User {
            println("${name} (성인) User를 생성합니다.")
            return User(name, 20) // 나이를 20살로 고정해서 성인 유저 만들기
        }

        // 다른 타입의 User를 만드는 팩토리 메서드.
        fun createTeenagerUser(name: String): User {
            println("${name} (청소년) User를 생성합니다.")
            return User(name, 15) // 나이를 15살로 고정해서 청소년 유저 만들기
        }

        // 상수도 companion object 안에 선언
        // User.MAX_AGE 처럼 접근합니다.
        const val MAX_AGE = 100 // const val은 컴파일 시점에 값이 결정되는 상수
    }

    fun introduce() {
        println("안녕하세요, 저는 ${name}이고 ${age}살입니다.")
    }
}

fun main() {
    println("--- User 객체 생성 ---")
    val user1 = User("김철수", 25)
    user1.introduce()

    val user2 = User("이영희", 18)
    user2.introduce()

    // companion object 안에 있는 totalUsersCount 변수는 클래스 이름으로 바로 접근 가능!
    println("현재까지 생성된 User 수: ${User.totalUsersCount}명")
    println()

    println("--- 팩토리 메서드를 이용한 User 생성 ---")
    // companion object 안에 있는 createAdultUser 함수도 클래스 이름으로 바로 접근 가능!
    val user3 = User.createAdultUser("박지성") // 나이를 직접 입력하지 않고, 함수가 알아서 성인 User를 만들어준다.
    user3.introduce()

    val user4 = User.createTeenagerUser("최유리")
    user4.introduce()

    println("현재까지 생성된 User 수: ${User.totalUsersCount}명")
    println("User의 최대 나이 상수: ${User.MAX_AGE}")
}