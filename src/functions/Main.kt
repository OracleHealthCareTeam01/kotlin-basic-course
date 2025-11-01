fun main() {
    // =================== 1) Normal Functions (일반 함수) ===================
    fun add(a: Int, b: Int): Int {
        return a + b
    }
    val sum = add(10, 20)
    println("add(10, 20) = $sum") // 출력: add(10, 20) = 30

    // 일반 함수 특징:
    // 1. 이름을 가진 코드 블록
    // 2. 입력 매개변수(parameter)와 반환값(return)을 가질 수 있음
    // 3. 다른 함수 안, 밖 어디서든 정의 가능
    // 4. 기본값(default) 매개변수와 named argument 가능
    fun greet(name: String = "Guest") = "Hello, $name!"
    println(greet())              // 출력: Hello, Guest!
    println(greet("Junwoo"))      // 출력: Hello, Junwoo!

    // =================== 2) Extension Functions (확장 함수) ===================
    // 기존 클래스에 새로운 함수를 추가할 수 있음
    fun String.shout(): String {
        return this.uppercase() + "!"
    }
    val message = "kotlin is fun"
    println(message.shout())      // 출력: KOTLIN IS FUN!

    // 확장 함수 특징:
    // 1. 원래 클래스 정의를 수정하지 않고 새로운 함수 추가 가능
    // 2. 첫 번째 수신 객체를 'this'로 사용
    // 3. 표준 라이브러리에도 자주 사용 (예: listOf(...).filter {...}, string.uppercase())

    // =================== 3) Lambda Functions (람다 함수, 익명 함수) ===================
    // 1) 변수에 할당
    val multiply: (Int, Int) -> Int = { x, y -> x * y }
    println("multiply(5, 3) = ${multiply(5, 3)}") // 출력: multiply(5, 3) = 15

    // 2) 간단한 컬렉션 처리 예시
    val numbers = listOf(1, 2, 3, 4, 5)
    val evenNumbers = numbers.filter { it % 2 == 0 } // it는 단일 매개변수 기본 이름
    println("evenNumbers = $evenNumbers")             // 출력: evenNumbers = [2, 4]

    // 3) 람다로 map 변환
    val squared = numbers.map { it * it }
    println("squared = $squared")                     // 출력: squared = [1, 4, 9, 16, 25]

    // 4) 람다를 인자로 전달 (high-order function)
    fun operate(x: Int, y: Int, op: (Int, Int) -> Int): Int {
        return op(x, y)
    }
    val result = operate(7, 3) { a, b -> a - b } // 람다를 직접 전달
    println("operate(7, 3, sub) = $result")      // 출력: operate(7, 3, sub) = 4

    // 람다 특징:
    // 1. 익명 함수(이름 없는 함수)
    // 2. 변수에 할당 가능, 함수 인자로 전달 가능
    // 3. 마지막 식이 자동으로 반환값이 됨
    // 4. 단일 매개변수일 때 it 키워드 사용 가능
}
