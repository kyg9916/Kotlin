fun main() {
    val originalStudent = DataStudent("초록자두", 38, 1)
    println("원본 학생: $originalStudent")

    // 1. 모든 속성을 그대로 복사하여 새로운 객체 생성
    val copiedStudent = originalStudent.copy()
    println("복사된 학생 (동일): $copiedStudent")
    println("원본과 복사본이 같은 객체인가? ${originalStudent === copiedStudent}") // false, 내용은 같지만 다른 메모리 주소

    // 2. 일부 속성만 변경하여 복사 (name만 변경)
    val updatedStudent = originalStudent.copy(name = "빨간자두")
    println("이름 변경된 학생: $updatedStudent")

    // 3. 여러 속성 변경하여 복사 (age와 grade 변경)
    val grownUpStudent = originalStudent.copy(age = 39, grade = 3)
    println("빨갛게 익은 자두 학생: $grownUpStudent")

    println("---- copy 끝 ----\n")

    println("---- 구조 분해 선언 시작 ---- \n")

    val person = DataPerson("초록자두", 38)

    val (name, age) = person
    println("이름: $name, 나이: $age")

    // 특정 속성만 필요할 경우 건너뛰기 (언더스코어 _ 사용)
    val (_, personAge) = person // 이름은 필요 없고 나이만 필요할 때
    println("나이 (건너뛰기): $personAge")

    // 반복문에서도 유용하게 사용될 수 있음
    val people = listOf(DataPerson("빨간자두", 39), DataPerson("분홍자두", 40))
    println("\n--- 자두 목록 ---")
    for ((pName, pAge) in people) {
        println("이름: $pName, 나이: $pAge")
    }
}

data class DataStudent(val name: String, val age: Int, val grade: Int)
data class DataPerson(val name: String, val age: Int)


// 연습문제

/*
// 1. Product 데이터 클래스 생성
data class Product(val name: String, val price: Int, val stock: Int)

fun main() {
    // 2. 객체 생성 및 출력
    val product1 = Product("T-shirt", 20000, 50)
    println(product1)

    // 3. 객체 비교
    val product2 = Product("T-shirt", 20000, 50)
    println("product1 == product2: ${product1 == product2}")

    val product3 = Product("T-shirt", 20000, 40)
    println("product1 == product3: ${product1 != product3}")

    // 4. copy() 활용
    val updatedProduct = product1.copy(stock = 45)
    println("Updated Product: $updatedProduct")

    // 5. 구조 분해 선언 활용
    val (productName, productPrice) = product1
    println("Product Name: $productName, Product Price: $productPrice")
}*/
