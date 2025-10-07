open class Animal(val name: String) {
    fun breathe() {
        println("$name 이(가) 숨을 쉽니다.")
    }

    fun eat() {
        println("$name 이(가) 밥을 먹습니다.")
    }

    open fun makeSound() {
        println("$name 이(가) 소리를 냅니다.")
    }
}

class Dog2(name: String) : Animal(name) {
    fun fetch() {
        println("$name 이(가) 공을 가져옵니다.")
    }

    override fun makeSound() {
        println("$name 이(가) 멍멍 소리를 냅니다.")
    }
}

class Cat(name: String) : Animal(name) {
    fun scratch() {
        println("$name 이(가) 긁습니다.")
    }

    override fun makeSound() {
        println("$name 이(가) 야옹 소리를 냅니다.")
    }
}

// final class Dog(name: String) : Animal(name) { ... }
// 이렇게 하면 Dog를 상속받을 수 없게 됨

// 2. Animal 클래스를 상속받는 Dog 클래스
class Dog3(name: String) : Animal(name) {
    fun fetch() {
        println("$name 이(가 공을 가져옵니다.")
    }

    override fun makeSound() { // Animal의 makeSound를 Dog만의 방식으로 바꾸기
        println("$name 이(가 멍멍 짖습니다.")
    }
}

// 2. Animal 클래스를 상속받는 Cat 클래스
class Cat2(name: String) : Animal(name) {
    fun scratch() {
        println("$name 이(가 긁습니다.")
    }

    override fun makeSound() { // Animal의 makeSound를 Cat만의 방식으로 바꾸기
        println("$name 이(가 야옹야옹 웁니다.")
    }
}

// 3. super

class Wolf(name: String) : Animal(name) {
    override fun makeSound() {
        super.makeSound() // 부모 클래스인 Animal의 makeSound를 먼저 실행
        println("$name 이(가) 아우우우 하고 하울링합니다.") // 그리고 Wolf만의 소리를 내기.
    }

    fun hunt() {
        println("$name 이(가) 사냥을 합니다.")
    }
}

// 4. 추상메서드와 추상클래스

abstract class Keeper(val name: String) { // 추상 클래스 Keeper
    fun introduce() {
        println("안녕하세요, 저는 사육사 $name 입니다.")
    }

    abstract fun feedAnimal() // 추상 메서드: 어떻게 먹이를 줄지는 구현하지 않음
    abstract fun careAnimal() // 추상 메서드: 어떻게 돌볼지는 구현하지 않음
}

class DogKeeper(name: String) : Keeper(name) { // DogKeeper는 Keeper를 상속받음
    override fun feedAnimal() { // 추상 메서드 반드시 구현!
        println("$name 이(가) 강아지에게 사료를 줍니다.")
    }

    override fun careAnimal() { // 추상 메서드 반드시 구현!
        println("$name 이(가) 강아지와 산책을 합니다.")
    }

    fun trainDog() {
        println("$name 이(가) 강아지를 훈련시킵니다.")
    }
}

class CatKeeper(name: String) : Keeper(name) { // CatKeeper는 Keeper를 상속받음
    override fun feedAnimal() { // 추상 메서드 반드시 구현!
        println("$name 이(가) 고양이에게 습식 사료를 줍니다.")
    }

    override fun careAnimal() { // 추상 메서드 반드시 구현!
        println("$name 이(가) 고양이와 놀아줍니다.")
    }

    fun cleanLitterBox() {
        println("$name 이(가) 고양이 화장실을 청소합니다.")
    }
}

fun main() {

    println("--- 상속과 클래스 기본 start --- \n")
    val myDog = Dog2("바둑이")
    myDog.breathe()
    myDog.eat()
    myDog.makeSound()
    myDog.fetch()

    println("---")

    val myCat = Cat("나비")
    myCat.breathe()
    myCat.eat()
    myCat.makeSound()
    myCat.scratch()

    println("--- 상속과 클래스 기본 end ---\n ")

    println("--- Animal 클래스를 상속받는 Dog 클래스 ---\n ")

    val myDog2 = Dog3("바둑이")
    myDog.breathe()
    myDog.eat()
    myDog.makeSound() // 멍멍 짖습니다!
    myDog.fetch()

    println("---")

    val myCat2 = Cat("나비")
    myCat.breathe()
    myCat.eat()
    myCat.makeSound() // 야옹야옹 웁니다!
    myCat.scratch()

    println("---")

    // 새로운 동물 추가: 앵무새
    class Parrot(name: String) : Animal(name) {
        override fun makeSound() {
            println("$name 이(가) 안녕하세요! 하고 따라 말합니다.")
        }
    }

    val myParrot = Parrot("똘똘이")
    myParrot.makeSound() // 안녕하세요! 하고 따라 말합니다.

    println("--- Animal 클래스를 상속받는 Dog 클래스 끝 ---\n ")

    println("--- super 시작 ---\n ")

    val myWolf = Wolf("회색늑대")
    myWolf.breathe()
    myWolf.eat()
    myWolf.makeSound() // 부모의 소리 + 늑대의 하울링
    myWolf.hunt()

    println("--- super 끝 --- \n")
    println("--- 추상메서드와 추상클래스 시작 ---\n ")

    val dogKeeper = DogKeeper("철수")
    dogKeeper.introduce()
    dogKeeper.feedAnimal()
    dogKeeper.careAnimal()
    dogKeeper.trainDog()

    println("---")

    val catKeeper = CatKeeper("영희")
    catKeeper.introduce()
    catKeeper.feedAnimal()
    catKeeper.careAnimal()
    catKeeper.cleanLitterBox()

    // val someKeeper = Keeper("미정") // 에러! 추상 클래스는 직접 객체를 만들 수 없다.

    println("--- 추상메서드와 추상클래스 끝 ---\n ")
}
