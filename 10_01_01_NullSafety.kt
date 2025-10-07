fun main() {
    var name: String = "초록자두"
    // name = null // 컴파일 에러! String 타입은 null을 허용하지 않는다.

    var nullableName: String? = "빨간자두" // String? 타입은 null을 허용
    nullableName = null // 가능!

    println("-- ? --")
    println("일반 이름: $name")
    println("널이 될 수도 있는 이름: $nullableName")

    println("-- ?. --")
    safeNull()

    println("-- ?: --")
    elvis()
    println("-- 단정 연산자 --")
    nullsure()
    println("-- let, it --")
    let_it()

}

fun safeNull() {

    var nameTwo: String? = "분홍자두"
    var length1 = nameTwo?.length // name이 null이 아니면 길이를 계산하고, null이면 null 반환

    nameTwo = null
    var length2 = nameTwo?.length // name이 null이므로 length2는 null이 됩니다.

    println("분홍자두의 이름 길이: $length1") // 4
    println("null 이름의 길이: $length2")   // null

}

fun elvis() {


    var name: String? = "노랑자두"
    var displayName = name ?: "이름 없음" // name이 null이 아니면 name을 사용, null이면 "이름 없음" 사용

    name = null
    var anotherDisplayName = name ?: "알 수 없음" // name이 null이므로 "알 수 없음" 사용

    println("표시할 이름1: $displayName")         // David
    println("표시할 이름2: $anotherDisplayName") // 알 수 없음


}

fun nullsure() {

    var name: String? = "회색자두"
    var length1 = name!!.length // name은 null이 아니라고 확신하고 길이에 접근

    name = null
    // var length2 = name!!.length // 런타임 에러! NullPointerException 발생!
    // 주석을 풀고 실행하면 프로그램이 멈춘다.
    // 'name'이 null인데 'null이 아님'을 강요했기 때문

    println("회색자두의 이름 길이: $length1")
    // println("에러가 발생할 부분 (실행되지 않음): $length2")

}

fun let_it() {

    var message: String? = "안녕하세요, 초록자두님!"

    message?.let {
        // message가 null이 아닐 때만 이 블록이 실행된다.
        // 'it'은 null이 아님을 보장받은 message의 값이다.
        println("메시지: $it") // 조금 특이하지?
        println("메시지 길이: ${it.length}")
    }

    message = null

    message?.let {
        // message가 null이므로 이 블록은 실행되지 않는다.
        println("이 메시지는 출력되지 않는다.")
    }

    println("-----------------------")

    // let을 사용하여 여러 작업을 수행할 수도 있음
    var user: String? = "초록자두"
    user?.let { actualUser -> // 'it' 대신 다른 이름 (actualUser)을 사용할 수도 있음 // 여기서 화살표함수가 새로 나옴
        println("사용자 이름: $actualUser")
        println("환영합니다, $actualUser 님!")
        val reversedName = actualUser.reversed() // 이름을 뒤집자.
        println("뒤집힌 이름: $reversedName") // 두자록초 출력
    }

/*    // 사진 갤러리 이미지 예시 - 이건 어려우니 다음번에.. 라이브러리 쓸 때 다시 가져오자.
    var imageUrl: String? = "URL.."
    imageUrl?.let { url ->
        println("이미지를 로드합니다: $url")
        // 이미지 로드 로직 (예: Glide, Coil 라이브러리 사용)
        // loadImageView(url)
    }

    imageUrl = null
    imageUrl?.let { url ->
        println("이 이미지는 로드되지 않습니다.")
    }*/

}

