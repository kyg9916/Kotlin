// 웹페이지의 다양한 상태를 나타내는 sealed class를 정의
// 이 클래스는 'sealed' 키워드가 붙어 있어서,
// 이 파일 안(또는 같은 모듈 안)에서만 이 클래스를 상속받는 자식 클래스를 만들 수 있다.
sealed class PageState {
    // 1. 로딩 중인 상태를 나타내는 객체
    // 'object' 키워드는 이 상태가 특별한 데이터를 가지지 않고,
    // 단 하나의 인스턴스만 존재해도 충분할 때 사용
    object Loading : PageState()

    // 2. 데이터를 성공적으로 불러온 상태를 나타내는 클래스
    // 이 상태는 'data'를 가지고 있어야 하므로, String 타입의 'content'를 받는다.
    data class Success(val content: String) : PageState()

    // 3. 데이터를 불러오다 에러가 발생한 상태를 나타내는 클래스
    // 이 상태는 어떤 에러가 발생했는지 알려주는 'message'를 가진다.
    data class Error(val message: String) : PageState()

}

    // 만약 나중에 다른 상태(예: 초기 상태)를 추가하고 싶다면,
    // 이 PageState sealed class 안에서 새로운 클래스나 object를 추가

fun main() {
    // 다양한 페이지 상태들을 만들어서 테스트
    val loadingState = PageState.Loading
    val successState = PageState.Success("환영합니다! Kotlin 공식 문서 페이지입니다.")
    val errorState = PageState.Error("데이터를 불러오는데 실패했습니다. 네트워크 연결을 확인하세요.")

    // 각 상태에 따라 적절한 메시지를 출력하는 함수를 호출
    printPageState(loadingState)
    printPageState(successState)
    printPageState(errorState)

    // 만약 PageState에 새로운 자식 클래스를 추가했는데,
    // 아래 when 문에서 처리하지 않으면 컴파일 에러가 발생
    // 이것이 바로 'exhaustive' 체크의 힘입니다.
}

// PageState의 다양한 상태를 처리하는 함수
fun printPageState(state: PageState) {
    // 'when' 표현식을 사용하여 'state' 변수의 종류(어떤 PageState의 자식 클래스인지)에 따라
    // 다른 코드를 실행
    when (state) {
        // 'state'가 PageState.Loading 객체라면 이 블록의 코드를 실행
        PageState.Loading -> {
            println("페이지를 불러오는 중입니다...")
        }
        // 'state'가 PageState.Success 클래스의 인스턴스라면 이 블록의 코드를 실행
        // 이때, 'successState'라는 변수로 Success 객체를 받아와서 그 안에 있는 'content'에 접근할 수 있다.
        is PageState.Success -> {
            println("페이지 로딩 성공! 내용: ${state.content}")
        }
        // 'state'가 PageState.Error 클래스의 인스턴스라면 이 블록의 코드를 실행
        // 마찬가지로 'errorState'라는 변수로 Error 객체를 받아와서 'message'에 접근가능!
        is PageState.Error -> {
            println("페이지 로딩 실패! 오류 메시지: ${state.message}")
        }
        // else -> { // else를 제거해도 모든 상태를 처리했기 때문에 오류가 발생하지 않음
        //     println("알 수 없는 페이지 상태입니다.")
        // }
    }
    println("---")
}