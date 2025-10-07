// 1. 사용자 정의 예외 클래스 정의
// Exception 클래스를 상속받아 만든다..
// 생성자를 통해 오류 메시지를 전달
class InsufficientFundsException(message: String) : Exception(message)
class OverWithdrawalLimitException(message: String) : Exception(message)

class BankAccount(private var balance: Int) { // 은행 계좌 클래스

    private val WITHDRAWAL_LIMIT = 100000 // 한 번에 인출할 수 있는 최대 금액

    fun withdraw(amount: Int) {
        // 인출 금액이 0보다 작거나 같을 때
        if (amount <= 0) {
            // IllegalArgumentException은 이미 Kotlin/Java에 있는 예외
            throw IllegalArgumentException("인출 금액은 0보다 커야 합니다.")
        }

        // 2. 잔액 부족 예외 발생
        if (balance < amount) {
            // 직접 만든 InsufficientFundsException 예외를 발생
            // throw 키워드를 사용하여 예외 객체를 던집니다.
            throw InsufficientFundsException("잔액이 부족합니다. 현재 잔액: ${balance}원, 요청 금액: ${amount}원")
        }

        // 3. 인출 한도 초과 예외 발생
        if (amount > WITHDRAWAL_LIMIT) {
            // 직접 만든 OverWithdrawalLimitException 예외를 발생
            throw OverWithdrawalLimitException("한 번에 ${WITHDRAWAL_LIMIT}원을 초과하여 인출할 수 없습니다. 요청 금액: ${amount}원")
        }

        balance -= amount // 인출 성공
        println("${amount}원 인출 성공. 현재 잔액: ${balance}원")
    }

    fun getBalance(): Int {
        return balance
    }
}

fun main() {
    val myAccount = BankAccount(20000) // 20000원 잔액으로 계좌 생성

    // 다양한 인출 시도
    println("--- 인출 시도 1: 정상 인출 ---")
    try {
        myAccount.withdraw(5000) // 5000원 인출 시도
    } catch (e: Exception) {
        println("오류 발생: ${e.message}")
    }

    println("\n--- 인출 시도 2: 잔액 부족 ---")
    try {
        myAccount.withdraw(30000) // 30000원 인출 시도 (잔액 부족)
    } catch (e: InsufficientFundsException) { // 특정 사용자 정의 예외만 잡아서 처리
        println("잔액 부족 오류: ${e.message}")
    } catch (e: Exception) { // 그 외 다른 예외 처리
        println("알 수 없는 오류: ${e.message}")
    }

    println("\n--- 인출 시도 3: 인출 한도 초과 ---")
    try {
        myAccount.withdraw(120000) // 120000원 인출 시도 (한도 초과)
    } catch (e: OverWithdrawalLimitException) { // 특정 사용자 정의 예외만 잡아서 처리
        println("인출 한도 초과 오류: ${e.message}")
    } catch (e: Exception) {
        println("알 수 없는 오류: ${e.message}")
    }

    println("\n--- 인출 시도 4: 음수 금액 인출 ---")
    try {
        myAccount.withdraw(-1000) // 음수 금액 인출 시도
    } catch (e: IllegalArgumentException) {
        println("잘못된 입력 오류: ${e.message}")
    }

    println("\n최종 잔액: ${myAccount.getBalance()}원")
}
