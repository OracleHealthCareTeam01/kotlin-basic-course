fun main() {
    // ========== 1) if - else statement (statement and expression) ==========
    val a = 10
    val b = 20

    // if as statement (side-effect)
    if (a > b) {
        println("a > b") // (실행되지 않음)
    } else {
        println("a <= b") // 출력: a <= b
    }

    // if as expression (값을 반환)
    val max = if (a > b) a else b
    println("max = $max") // 출력: max = 20

    // 복잡한 경우 블록에서 마지막 식이 값이 됨
    val sign = if (a == b) {
        "equal"
    } else if (a > b) {
        "positive"
    } else {
        "negative"
    }
    println("sign = $sign") // 출력: sign = negative

    // ========== 2) when statement / expression ==========
    val x = 3
    when (x) { // when as statement
        1 -> println("one")                // (실행되지 않음)
        2, 3 -> println("two or three")    // 출력: two or three
        in 4..10 -> println("four..ten")   // (실행되지 않음)
        else -> println("other")           // (실행되지 않음)
    }

    // when as expression (값 반환)
    val desc = when {
        x % 2 == 0 -> "even"
        x % 2 != 0 -> "odd"
        else -> "unknown"
    }
    println("x is $desc") // 출력: x is odd

    // when의 다양한 패턴: 타입 체크, 컬렉션 포함, range 포함
    val obj: Any = "Kotlin"
    val typeDesc = when (obj) {
        is String -> "String of length ${obj.length}" // 스마트 캐스트 가능 -> 출력: String of length 6
        is Int -> "Int"
        else -> "Unknown"
    }
    println(typeDesc) // 출력: String of length 6

    // ========== 3) exceptions: try / catch / finally ==========
    val good = "100"
    val bad = "1a0"

    // 3-a) try-catch 사용: 예외 처리 (NumberFormatException)
    try {
        val n = Integer.parseInt(bad)          // 이 줄에서 NumberFormatException 발생
        println("parsed: $n")                  // 실행되지 않음
    } catch (e: NumberFormatException) {
        println("failed to parse bad -> ${e.message}") // 출력: failed to parse bad -> For input string: "1a0"
    } catch (e: Exception) {
        // 다른 예외 처리 (여러 catch 가능)
        println("other exception: ${e.message}")
    } finally {
        println("always runs (cleanup)")       // 출력: always runs (cleanup)
    }

    // 3-b) try as expression: 값을 반환할 수 있음
    val parsedOrNull: Int? = try {
        Integer.parseInt(good)
    } catch (e: NumberFormatException) {
        null
    }
    println("parsedOrNull = $parsedOrNull")    // 출력: parsedOrNull = 100

    // 3-c) rethrow 예시: 특정 예외만 처리하고 나머지는 다시 던짐
    try {
        riskyOperation()
    } catch (e: IllegalArgumentException) {
        println("handled IllegalArgumentException: ${e.message}") // (실행될 수도/안될 수도)
    } catch (e: Exception) {
        println("log and rethrow other exceptions")
        throw e // 재던짐(rethrow)
    }

    // ========== 4) null 관련 자주 쓰이는 패턴(컨트롤플로우와 결합) ==========
    val maybe: String? = null

    // safe-call + Elvis: if-else 없이 간결하게 기본값 사용
    val len = maybe?.length ?: -1
    println("length = $len") // 출력: length = -1

    // let과 when 결합: null이 아닌 경우만 상세 처리
    maybe?.let {
        when {
            it.length == 0 -> println("empty")
            it.length < 5 -> println("short")
            else -> println("long")
        }
    } ?: println("maybe is null") // 출력: maybe is null

    // !! 사용 예시 (주의) - 주석으로만 보여줌 (실제 실행하면 NPE)
    // val crash = maybe!!.length // <- 실행하면 kotlin.NullPointerException

    // ========== 끝 ==========
}

fun riskyOperation() {
    // 예시를 위해 임의로 예외 던지기 (주석 처리해서 main 흐름이 멈추지 않도록)
     //throw IllegalArgumentException("bad arg")
    // throw IllegalStateException("bad state")
}
