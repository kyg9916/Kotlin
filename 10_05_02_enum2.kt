import enums.Season
import enums.Weekday

// 10_05_02_enum2.kt

fun recommendActivity(day: Weekday) {
    when (day) { // day 변수의 값에 따라 다른 코드를 실행
        Weekday.MONDAY -> { // day가 MONDAY일 때
            println("${day.koreanName}: 새로운 한 주를 활기차게 시작해봐요!")
        }
        Weekday.TUESDAY, Weekday.WEDNESDAY, Weekday.THURSDAY -> { // day가 TUESDAY, WEDNESDAY, THURSDAY 중 하나일 때
            println("${day.koreanName}: 할 일을 계획하고 꾸준히 진행해봅시다.")
        }
        Weekday.FRIDAY -> { // day가 FRIDAY일 때
            println("${day.koreanName}: 주말을 맞이할 준비를 해요! 불금!")
        }
        Weekday.SATURDAY, Weekday.SUNDAY -> { // day가 SATURDAY, SUNDAY 중 하나일 때
            println("${day.koreanName}: 편안하게 쉬면서 재충전하는 시간!")
        }
        // 모든 enum 상수를 다루었으므로 'else'는 필요 없음
        // 만약 일부만 다루려면 'else' 또는 'else -> {}'를 추가해야 한다.
    }
}

// enums.Season enum을 main 함수에서 사용하기 위해 다시 정의.
enum class WeekdayWithKorean(val koreanName: String) {
    MONDAY("월요일"), TUESDAY("화요일"), WEDNESDAY("수요일"), THURSDAY("목요일"),
    FRIDAY("금요일"), SATURDAY("토요일"), SUNDAY("일요일")
}

fun main() {
    val today = Weekday.FRIDAY // 오늘은 금요일!

    println("--- 요일별 활동 추천 ---")
    recommendActivity(today)
    recommendActivity(Weekday.MONDAY)
    recommendActivity(Weekday.SUNDAY)

    println("\n--- 계절별 옷차림 추천 ---")
    val currentSeason = Season.WINTER

    when (currentSeason) {
        Season.SPRING -> println("따뜻한 가디건이나 얇은 점퍼를 준비하세요.")
        Season.SUMMER -> println("시원한 반팔과 반바지가 좋아요. 선크림도 필수!")
        Season.AUTUMN -> println("쌀쌀하니 트렌치코트나 니트를 입으세요.")
        Season.WINTER -> println("두꺼운 패딩과 목도리, 장갑으로 완전 무장하세요!")
    }
}