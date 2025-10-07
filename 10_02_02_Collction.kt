fun main() {

    println("---- List 변경 불가능 ----")
    // listOf()를 사용해서 읽기 전용 리스트를 만든다.
    val studentNames = listOf("철수", "영희", "민수", "철수")

    println("우리 반 친구들: $studentNames")
    println("첫 번째 친구: ${studentNames[0]}") // 첫 번째 친구는 0번 인덱스로 접근
    println("세 번째 친구: ${studentNames[2]}")

    // studentNames.add("지혜") // <- 이렇게 추가하려고 하면 오류가 발생해요! 읽기 전용이니까

    println("---- List 변경 불가능  -End --- \n")

    println("---- List mutableListOf --- \n")

    // mutableListOf()를 사용해서 변경 가능한 리스트를 만든다.
    val shoppingCart = mutableListOf("사과", "바나나", "딸기")
    println("현재 장바구니: $shoppingCart")

    // 추가하기
    shoppingCart.add("오렌지")
    println("오렌지 추가 후: $shoppingCart")

    //  삭제하기
    shoppingCart.remove("바나나")
    println("바나나 삭제 후: $shoppingCart")

    // 변경하기 (세 번째 과일을 포도로 바꾸기)
    shoppingCart[2] = "포도" // 인덱스 2번 (세 번째) 요소를 "포도"로 변경
    println("딸기 -> 포도 변경 후: $shoppingCart")

    // 갯수 확인
    println("장바구니에 담긴 물건 갯수: ${shoppingCart.size}")

    // 모든 내용 지우기
    shoppingCart.clear()
    println("모든 물건 지운 후: $shoppingCart")

    println("---- List mutableListOf end --- \n")
    println("---- Set ----")

        // setOf()를 사용해서 읽기 전용 Set을 만든다.
        val lotteryNumbers = setOf(10, 25, 10, 33, 5, 25)
        println("이번 주 로또 번호 (중복 제거): $lotteryNumbers") // 10과 25가 한 번씩만 나타남

        println("5번이 로또 번호에 포함되어 있나요? ${lotteryNumbers.contains(5)}")
        println("1번이 로또 번호에 포함되어 있나요? ${lotteryNumbers.contains(1)}")

        // Set은 순서가 없기 때문에 인덱스로 접근할 수 없음
        // println(lotteryNumbers[0]) // <- 이렇게 하면 오류가 발생

    println("---- set end \n ")

    println("---- mutableSetof start \n ----")

    // mutableSetOf()를 사용해서 변경 가능한 Set을 만들기
    val userNicknames = mutableSetOf("코틀린짱", "안드로이드고수", "코틀린짱")
    println("현재 회원 닉네임: $userNicknames") // "코틀린짱"이 한 번만

    // 새로운 닉네임 추가
    userNicknames.add("초록자두")
    println("새 닉네임 추가 후: $userNicknames")

    // 이미 있는 닉네임 추가 시도 (변화 없음)
    userNicknames.add("안드로이드고수")
    println("중복 닉네임 추가 시도 후: $userNicknames") // 변화가 없음

    // 🗑닉네임 삭제
    userNicknames.remove("코틀린짱")
    println("닉네임 삭제 후: $userNicknames")

    // 갯수 확인
    println("현재 회원 수: ${userNicknames.size}")

    println("---- mutableSetof end \n ----")


    println(" --- mapof ---")

    // mapOf()를 사용해서 읽기 전용 Map을 만들기
    // 키 to 값 형태로 작성
    val studentScores = mapOf(
        "철수" to 85,
        "영희" to 92,
        "민수" to 78
    )
    println("학생별 점수: $studentScores")

    //  '키'로 '값' 찾기
    println("영희의 점수: ${studentScores["영희"]}")
    println("철수의 점수: ${studentScores.get("철수")}") // .get() 함수를 사용해도 됨

    // 없는 키를 찾으면? null (없다)을 반환
    println("지혜의 점수: ${studentScores["지혜"]}")

    println("--- mutableMapof ---")

    val phoneBook = mutableMapOf(
        "엄마" to "010-1234-5678",
        "아빠" to "010-9876-5432"
    )
    println("현재 주소록: $phoneBook")

    //  새로운 연락처 추가
    phoneBook["친구"] = "010-1111-2222"
    println("친구 추가 후: $phoneBook")

    //  기존 연락처 번호 변경 (키가 같으면 값이 덮어씌워짐)
    phoneBook["엄마"] = "010-3333-4444"
    println("엄마 번호 변경 후: $phoneBook")

    //  연락처 삭제
    phoneBook.remove("아빠")
    println("아빠 연락처 삭제 후: $phoneBook")

    // 키와 값만 따로 가져오기
    println("주소록에 있는 이름들 (키): ${phoneBook.keys}")
    println("주소록에 있는 전화번호들 (값): ${phoneBook.values}")

    // 갯수 확인
    println("현재 연락처 갯수: ${phoneBook.size}")

    println("--- for each ---")

    val fruits = listOf("사과", "바나나", "체리")

    println("--- forEach로 과일 목록 출력 ---")
    fruits.forEach { fruit -> // 'fruit'은 각각의 요소(사과, 바나나, 체리)를 나타내는 임시 변수 이름
        println("내가 좋아하는 과일: $fruit")
    }

    val studentGrades = mapOf("준수" to "A", "하윤" to "B", "서진" to "A")
    println("\n--- forEach로 학생 성적 출력 ---")
    studentGrades.forEach { entry -> // Map은 키-값 쌍(Entry)으로 반복
        println("${entry.key} 학생의 성적은 ${entry.value} 입니다.")
    }
    // 더 간단하게 키와 값을 바로 받을 수도 있다.
    studentGrades.forEach { (name, grade) ->
        println("(${name}, ${grade})")
    }

    println("--- indices  ---")
    val colors = listOf("빨강", "초록", "파랑")

    println("--- indices로 색상 목록 출력 ---")
    for (i in colors.indices) { // colors.indices는 0, 1, 2... 같은 인덱스 숫자들을 의미
        println("${i + 1}번째 색깔: ${colors[i]}") // i+1은 순서를 1부터 시작하게 보여주기 위함
    }

    println("--- withIndex --- ")

    val animals = listOf("사자", "호랑이", "코끼리")

    println("--- withIndex()로 동물 목록 출력 ---")
    for ((index, animal) in animals.withIndex()) { // index에는 인덱스, animal에는 값이 들어온다.
        println("${index + 1}번 동물은 $animal 입니다.")
    }
}