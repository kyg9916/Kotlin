import enums.Season
import enums.Weekday

fun main() {
    val today = Weekday.WEDNESDAY // 오늘을 수요일로 정한다.

    println("오늘은 ${today.name} 입니다.")

    // 🔑 ordinal 프로퍼티
    // enum 상수가 정의된 순서(0부터 시작)를 숫자로 알려준다.
    println("${today.name}는 ${today.ordinal}번째 요일입니다.")

    val weekendDay = Weekday.SATURDAY
    println("주말은 ${weekendDay.name}이고, ${weekendDay.ordinal}번째입니다.")

    // 모든 enum 상수들을 반복하여 출력할 수도 있음
    println("\n--- 모든 요일 ---")
    for (day in Weekday.values()) { // enums.Weekday.values()는 모든 enum 상수들의 배열을 반환
        println("${day.name}는 ${day.ordinal}번째 입니다.")
    }

    // 문자열을 enum 상수로 변환할 수도 있습니다.
    val myFavoriteDayString = "FRIDAY"
    val myFavoriteDay = Weekday.valueOf(myFavoriteDayString)
    println("\n내가 가장 좋아하는 요일은 ${myFavoriteDay.name} 입니다!")

    println("==== enum 메서드 구현 ====")

    val currentSeason = Season.SUMMER

    println("현재 계절: ${currentSeason.koreanName}") // SUMMER 상수의 koreanName "여름" 출력
    println("이름: ${currentSeason.name}") // SUMMER 상수의 name "SUMMER" 출력
    println("순서: ${currentSeason.ordinal}") // SUMMER 상수의 ordinal 1 출력 (SPRING이 0)
    println(currentSeason.getDescription()) // SUMMER 상수의 getDescription() 호출
    println(currentSeason.getTemperatureInfo()) // SUMMER 상수의 getTemperatureInfo() 호출

    println("\n--- 모든 계절 정보 ---")
    for (season in Season.values()) {
        println("${season.koreanName}: ${season.getDescription()}")
    }

    println("==== enum 메서드 구현끝 ==== \n")
}