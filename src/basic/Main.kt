fun main(args: Array<String>) {
// ========== val vs var ==========
    val aVal: Int = 10                 // immutable (한 번 할당하면 재할당 불가)
    // aVal = 20 // <- 이 줄을 주석 해제하면 컴파일 에러

    var aVar: Int = 10                 // mutable (나중에 값 변경 가능)
    aVar = 20
    println("aVal: $aVal, aVar: $aVar") // 출력: aVal: 10, aVar: 20

    // ========== 기본 타입: Int,
    // Long, String, Double, Float ==========
    val anInt: Int = 42
    val aLong: Long = 1234567890123L    // Long 리터럴은 끝에 'L' 붙임
    val aString: String = "Hello Kotlin"
    val aDouble: Double = 3.14159       // 소수 기본은 Double
    val aFloat: Float = 2.5f            // Float 리터럴은 끝에 'f' 또는 'F' 붙임

    println("Int: $anInt")              // 출력: Int: 42
    println("Long: $aLong")             // 출력: Long: 1234567890123
    println("String: $aString")         // 출력: String: Hello Kotlin
    println("Double: $aDouble, Float: $aFloat")
    // 출력: Double: 3.14159, Float: 2.5

    // ========== 산술 연산자 (Arithmetic) ==========
    val x = 7
    val y = 3
    println("x + y = ${x + y}")         // 출력: x + y = 10
    println("x - y = ${x - y}")         // 출력: x - y = 4
    println("x * y = ${x * y}")         // 출력: x * y = 21
    println("x / y = ${x / y}")         // 정수 나눗셈 -> 출력: x / y = 2
    println("x.toDouble() / y = ${x.toDouble() / y}") // 실수 나눗셈 -> 출력: 2.3333333333333335
    println("x % y = ${x % y}")         // 나머지 -> 출력: x % y = 1

    // ========== 비교 연산자 (Comparison) ==========
    println("x == y: ${x == y}")        // 출력: x == y: false
    println("x != y: ${x != y}")        // 출력: x != y: true
    println("x > y: ${x > y}")          // 출력: x > y: true
    println("x < y: ${x < y}")          // 출력: x < y: false
    println("x >= y: ${x >= y}")        // 출력: x >= y: true
    println("x <= y: ${x <= y}")        // 출력: x <= y: false

    // ========== 논리 연산자 (Logical) ==========
    val p = true
    val q = false
    println("p && q: ${p && q}")        // and -> 출력: p && q: false
    println("p || q: ${p || q}")        // or  -> 출력: p || q: true
    println("!p: ${!p}")                // not -> 출력: !p: false

    // ========== 문자열 템플릿 (String templates) ==========
    val name = "Junwoo"
    val age = 26
    println("Name: $name, Age: $age")   // 출력: Name: Junwoo, Age: 26
    println("Next year age: ${age + 1}")// 표현식 사용 -> 출력: Next year age: 27

    // ========== 추가: 자동 타입 추론과 형변환 예시 ==========
    val inferred = 5       // 컴파일러가 Int로 추론
    val big = 2147483648L  // Int 범위를 넘으면 Long으로 추론 (L 표기 권장)
    println("inferred is Int? ${inferred is Int}") // 출력: inferred is Int? true
    println("big is Long? ${big is Long}")         // 출력: big is Long? true
}