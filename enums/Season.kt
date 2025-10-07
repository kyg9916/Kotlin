package enums

// Season

enum class Season(val koreanName: String, val averageTemperature: Int) {

    SPRING("봄", 15) { // 봄은 괄호로 추가 정보를 가진다.
        override fun getDescription(): String {
            return "${koreanName}은 꽃이 피고 따뜻해요. 평균 기온은 ${averageTemperature}도 입니다."
        }
    },
    SUMMER("여름", 28) {
        override fun getDescription(): String {
            return "${koreanName}은 덥고 휴가를 가기 좋아요. 평균 기온은 ${averageTemperature}도 입니다."
        }
    },
    AUTUMN("가을", 18) {
        override fun getDescription(): String {
            return "${koreanName}은 단풍이 들고 시원해요. 평균 기온은 ${averageTemperature}도 입니다."
        }
    },
    WINTER("겨울", -5) {
        override fun getDescription(): String {
            return "${koreanName}은 눈이 오고 추워요. 평균 기온은 ${averageTemperature}도 입니다."
        }
    }; // enum 상수가 끝나고 프로퍼티/메서드가 시작될 때는 세미콜론(;)을 붙여준다.

    // 모든 enum 상수가 공통으로 가질 추상 메서드 (하위 상수가 반드시 구현해야 함)
    abstract fun getDescription(): String

    // enum 상수가 공통으로 가질 일반 메서드 (각 상수가 재정의할 필요 없음)
    fun getTemperatureInfo(): String {
        return "이 계절의 평균 온도는 ${averageTemperature}도 입니다."
    }
}