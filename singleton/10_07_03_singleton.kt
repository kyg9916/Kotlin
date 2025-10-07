// 'Clickable'이라는 인터페이스(규칙)
// 이 규칙을 따르는 객체는 반드시 'onClick()' 이라는 기을 가지고 있어야 한다.
interface Clickable {
    fun onClick() // 클릭했을 때 할 일
}

// 'SoundPlayer'라는 추상 클래스
// 이 클래스는 'playBGM()'이라는 추상 메서드를 가지고 있고,
// 이 클래스를 상속받는 객체는 반드시 'playBGM()'을 구현해야 한다.
abstract class SoundPlayer {
    abstract fun playBGM() // 배경 음악 재생
    fun playEffectSound(effectName: String) {
        println("${effectName} 효과음 재생!")
    }
}


fun main() {
    println("--- 익명 객체: 인터페이스 구현 ---")
    // Clickable 인터페이스를 구현하는 익명 객체를 만든다.
    // 'object : Clickable' 이라고 하면, 'Clickable 규칙을 따르는 이름 없는 객체'를 바로 만든다는 의미이다.
    val buttonClickListener = object : Clickable {
        override fun onClick() { // Clickable 인터페이스의 onClick() 기능을 반드시 구현해야 한다.
            // 따라서 반드시 오버라이드 되어야 한다.
            println("버튼이 클릭되었습니다! 새로운 화면으로 이동합니다.")
        }
        // 이 익명 객체 안에서만 사용할 수 있는 추가적인 변수나 함수도 가질 수 있다.
        // 이는 우리가 추상메서드 할 때 한 바 있다.
        val clickCount = 0
    }

    // 익명 객체의 기능을 사용합니다.
    buttonClickListener.onClick()
    // println(buttonClickListener.clickCount) // 주석 해제하면 에러: 외부에서는 접근 못함!

    println()

    println("--- 익명 객체: 추상 클래스 상속 및 구현 ---")
    // SoundPlayer 추상 클래스를 상속받는 익명 객체를 만든다.
    val gameSoundManager = object : SoundPlayer() { // 추상 클래스이므로 ()를 붙여 호출
        var currentBGM: String = "없음"

        override fun playBGM() { // SoundPlayer의 playBGM()을 반드시 구현
            currentBGM = "웅장한 게임 배경음악"
            println("현재 BGM: ${currentBGM}을 재생합니다.")
        }
        // SoundPlayer가 이미 가지고 있는 playEffectSound()는 그대로 사용할 수 있다.
    }

    gameSoundManager.playBGM()
    gameSoundManager.playEffectSound("폭발")
    gameSoundManager.playEffectSound("점프")
    println("현재 재생 중인 BGM: ${gameSoundManager.currentBGM}")
}

// 익명 객체를 함수 인자로 넘길 수도 있음
fun processClick(listener: Clickable) {
    listener.onClick()
}

fun exampleWithFunction() {
    processClick(object : Clickable { // 함수에 인자로 넘겨주기 위해 익명 객체를 바로 생성 가능
        override fun onClick() {
            println("함수 내부에서 처리된 클릭 이벤트!")
        }
    })
}