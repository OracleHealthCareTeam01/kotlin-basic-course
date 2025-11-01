fun main(args: Array<String>) {

    // ========== toIntOrNull ==========
    val goodStr: String = "123"
    val badStr: String = "12a3"
    val maybeNullStr: String? = null

    val n1: Int? = goodStr.toIntOrNull()
    println("goodStr.toIntOrNull() -> $n1")    // 출력: goodStr.toIntOrNull() -> 123

    val n2: Int? = badStr.toIntOrNull()
    println("badStr.toIntOrNull() -> $n2")     // 출력: badStr.toIntOrNull() -> null
    // toIntOrNull은 변환 불가하면 예외 대신 null을 반환합니다. (숫자범위 초과도 null)

    // ========== check NPE (explicit null-check) ==========
    if (maybeNullStr != null) {
        // 여기서는 컴파일러가 smart-cast 해주므로 안전하게 사용 가능
        println("maybeNullStr length = ${maybeNullStr.length}") // (실제로는 실행되지 않음; maybeNullStr == null)
    } else {
        println("maybeNullStr is null")        // 출력: maybeNullStr is null
    }

    // ========== avoiding NPE using '?:' (Elvis operator) ==========
    // safe-call ?. 와 엘비스 ?:를 조합해 흔히 사용합니다.
    val parsedOrZero: Int = maybeNullStr?.toIntOrNull() ?: 0
    println("maybeNullStr?.toIntOrNull() ?: 0 -> $parsedOrZero") // 출력: maybeNullStr?.toIntOrNull() ?: 0 -> 0

    // ========== safe-call ?. + let ==========
    // 값이 null이 아닐 때만 어떤 작업을 하고 싶을 때
    goodStr.toIntOrNull()?.let { value ->
        println("parsed goodStr in let: $value") // 출력: parsed goodStr in let: 123
    }

    maybeNullStr?.toIntOrNull()?.let {
        // 이 블록은 실행되지 않음 (maybeNullStr == null)
        println("won't print")
    } ?: println("maybeNullStr couldn't be parsed or was null")
    // 출력: maybeNullStr couldn't be parsed or was null

    // ========== non-null assertion (!!) - 주의 ==========
    // !! 는 "절대 null 아님"을 강제합니다. 만약 값이 null이면 즉시 NPE 발생.
    // val crash: Int = maybeNullStr!!.toInt() // <- 실행하면 kotlin.NullPointerException (NPE) 발생

    // ========== other helpful utilities ==========
    // checkNotNull / requireNotNull 등은 런타임에서 null이면 즉시 예외를 던져 빠르게 실패(fail-fast)하게 함.
    // val must: String = checkNotNull(maybeNullStr) { "value required" } // <- IllegalStateException with message
}
