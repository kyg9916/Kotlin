package singleton

// 10_07_01_singleton.kt

object MusicPlayer {
    var currentSong: String = "재생 중인 노래 없음"
    var volume: Int = 5

    fun play(song: String) {
        currentSong = song
        println("${currentSong}을 재생합니다. 볼륨: $volume")
    }

    fun stop() {
        println("음악 재생을 중지합니다.")
        currentSong = "재생 중인 노래 없음"
    }

    fun changeVolume(newVolume: Int) {
        if (newVolume in 0..10) {
            volume = newVolume
            println("볼륨을 ${volume}으로 변경했습니다.")
        } else {
            println("볼륨은 0에서 10 사이로 설정해주세요.")
        }
    }

    class User {
        var name: String
        var age: Int

        constructor(name: String, age: Int) {
            this.name = name
            this.age = age
            totalUsersCount++
        }

        companion object {
            var totalUsersCount: Int = 0

            fun createAdultUser(name: String): User {
                println("${name} (성인) User를 생성합니다.")
                return User(name, 20)
            }

            fun createTeenagerUser(name: String): User {
                println("${name} (청소년) User를 생성합니다.")
                return User(name, 15)
            }

            const val MAX_AGE = 100
        }

        fun introduce() {
            println("안녕하세요, 저는 ${name}이고 ${age}살입니다.")
        }
    }
}

fun main() {
    println("--- MusicPlayer 첫 번째 사용 ---")
    MusicPlayer.play("아이유 - 좋은 날")
    MusicPlayer.changeVolume(7)
    println("현재 노래: ${MusicPlayer.currentSong}, 현재 볼륨: ${MusicPlayer.volume}")
    println()

    println("--- MusicPlayer 두 번째 사용 ---")
    MusicPlayer.play("BTS - Dynamite")
    MusicPlayer.changeVolume(3)
    println("현재 노래: ${MusicPlayer.currentSong}, 현재 볼륨: ${MusicPlayer.volume}")
    println()

    val player1 = MusicPlayer
    val player2 = MusicPlayer
    println("player1과 player2는 같은 객체인가요? ${player1 === player2}")
    println()

    println("--- User 객체 생성 ---")
    val user1 = MusicPlayer.User("김철수", 25)
    user1.introduce()

    val user2 = MusicPlayer.User("이영희", 18)
    user2.introduce()

    println("현재까지 생성된 User 수: ${MusicPlayer.User.totalUsersCount}명")
    println()

    println("--- 팩토리 메서드를 이용한 User 생성 ---")
    val user3 = MusicPlayer.User.createAdultUser("박지성")
    user3.introduce()

    val user4 = MusicPlayer.User.createTeenagerUser("최유리")
    user4.introduce()

    println("현재까지 생성된 User 수: ${MusicPlayer.User.totalUsersCount}명")
    println("User의 최대 나이 상수: ${MusicPlayer.User.MAX_AGE}")
}
