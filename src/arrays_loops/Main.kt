fun main() {
    // ========== 배열: intArrayOf, size, lastIndex, index out of bound, getOrNull ==========
    val arr = intArrayOf(10, 20, 30)
    println("arr: ${arr.joinToString()}")                 // 출력: arr: 10, 20, 30
    println("arr.size = ${arr.size}")                     // 출력: arr.size = 3
    println("arr.lastIndex = ${arr.lastIndex}")           // 출력: arr.lastIndex = 2

    // 직접 인덱스로 접근 (정상)
    println("arr[1] = ${arr[1]}")                         // 출력: arr[1] = 20

    // 인덱스 범위를 벗어나 접근하면 런타임 예외 발생 (아래 줄을 주석 해제하면 프로그램이 크래시)
    // println(arr[10]) // <- java.lang.ArrayIndexOutOfBoundsException

    // 안전하게 접근하려면 getOrNull 사용
    println("arr.getOrNull(10) = ${arr.getOrNull(10)}")   // 출력: arr.getOrNull(10) = null
    val valueOrZero = arr.getOrNull(10) ?: 0
    println("valueOrZero = $valueOrZero")                 // 출력: valueOrZero = 0

    // ========== 문자열 toIntOrNull ==========
    val good = "42"
    val bad = "4a2"
    println("good.toIntOrNull() = ${good.toIntOrNull()}") // 출력: good.toIntOrNull() = 42
    println("bad.toIntOrNull() = ${bad.toIntOrNull()}")   // 출력: bad.toIntOrNull() = null

    // toIntOrNull 결과와 Elvis 연산자 결합
    val n = bad.toIntOrNull() ?: -1
    println("parsed n = $n")                              // 출력: parsed n = -1

    // ========== Kotlin List (immutable vs mutable) ==========
    val immutableList = listOf("a", "b", "c")
    println("immutableList = $immutableList")             // 출력: immutableList = [a, b, c]
    println("immutableList.size = ${immutableList.size}") // 출력: immutableList.size = 3
    println("immutableList.lastIndex = ${immutableList.lastIndex}") // 출력: immutableList.lastIndex = 2
    // immutableList.add("d") // 컴파일 에러: Read-only

    val mutableList = mutableListOf(1, 2, 3)
    println("mutableList before = $mutableList")          // 출력: mutableList before = [1, 2, 3]
    mutableList.add(4)
    println("mutableList after add = $mutableList")       // 출력: mutableList after add = [1, 2, 3, 4]
    val removed = mutableList.removeAt(1)
    println("removed = $removed, mutableList = $mutableList") // 출력: removed = 2, mutableList = [1, 3, 4]

    // getOrNull은 List에도 있음
    println("mutableList.getOrNull(10) = ${mutableList.getOrNull(10)}") // 출력: mutableList.getOrNull(10) = null

    // ========== loops: for (elements), for (indices), forEach, forEachIndexed ==========
    println("for (elem in arr):")
    for (elem in arr) {
        print("$elem ")                                   // 출력 라인: 10 20 30
    }
    println()                                            // 줄바꿈

    println("for (i in arr.indices):")
    for (i in arr.indices) {
        println("index $i -> ${arr[i]}")                 // 출력: index 0 -> 10  (다음 줄) index 1 -> 20 ...
    }

    println("arr.withIndex():")
    for ((index, value) in arr.withIndex()) {
        println("[$index] = $value")                     // 출력: [0] = 10  (다음 줄) [1] = 20 ...
    }

    println("mutableList.forEach:")
    mutableList.forEach { println(it) }                  // 출력: 1 3 4 (각 줄)

    println("mutableList.forEachIndexed:")
    mutableList.forEachIndexed { idx, v -> println("$idx -> $v") } // 출력: 0 -> 1 ...

    // ========== while loop ==========
    var i = 0
    println("while loop:")
    while (i < arr.size) {
        println("i=$i, arr[i]=${arr[i]}")                // 출력: i=0, arr[i]=10 ...
        i++
    }

    // ========== ranges and steps in loops ==========
    println("for (i in 1..5 step 2):")
    for (j in 1..5 step 2) print("$j ")                  // 출력 라인: 1 3 5
    println()

    println("for (i in 5 downTo 1):")
    for (j in 5 downTo 1) print("$j ")                   // 출력 라인: 5 4 3 2 1
    println()

    // ========== nullable collections pattern (null-check tips) ==========
    val nullableList: List<String?> = listOf("x", null, "z")
    for (s in nullableList) {
        // 안전하게 다루기: let 사용
        s?.let { println("non-null element: $it") } ?: println("encountered null")
    }
    // 출력: non-null element: x  (다음 줄) encountered null  (다음) non-null element: z

    // ========== 요약 출력 ==========
    println("done")
}
