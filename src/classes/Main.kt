// ===== Top-level declarations (main 밖에 둬야 함) =====
class Person(val name: String, var age: Int)

data class DataPerson(val name: String, val age: Int)

sealed class Shape {
    data class Circle(val radius: Double) : Shape()
    data class Rectangle(val width: Double, val height: Double) : Shape()
}

enum class Color(val rgb: Int) {
    RED(1),
    GREEN(2),
    BLUE(3)
}

// ===== main =====
fun main() {
    // =================== 1) Normal Class (일반 클래스) ===================
    val p1 = Person("Alice", 25)
    val p2 = Person("Alice", 25)

    println("p1: $p1") // 출력 예시: p1: Person@6f94fa3e  -> 일반 클래스는 기본 toString()이 주소/hash 형태
    println("p1 == p2: ${p1 == p2}") // 출력: p1 == p2: false  -> 기본 equals는 참조 비교 (다른 객체이므로 false)
    println("p1 === p2: ${p1 === p2}") // 출력: p1 === p2: false -> 참조 동일성(레퍼런스 비교)

    // =================== 2) Data Class (데이터 클래스) ===================
    val dp1 = DataPerson("Bob", 30)
    val dp2 = DataPerson("Bob", 30)

    println("dp1: $dp1") // 출력: dp1: DataPerson(name=Bob, age=30)  -> data class는 자동 toString()
    println("dp1 == dp2: ${dp1 == dp2}") // 출력: dp1 == dp2: true  -> data class는 내용 기반 equals 자동 생성
    println("dp1 === dp2: ${dp1 === dp2}") // 출력: dp1 === dp2: false -> 레퍼런스는 다른 객체

    // ========== 3) Copying data class ==========
    val dp3 = dp1.copy(age = 31)
    println("dp3: $dp3") // 출력: dp3: DataPerson(name=Bob, age=31)

    // ========== 4) Sealed Class and describeShape ==========
    fun describeShape(shape: Shape): String {
        return when (shape) {
            is Shape.Circle -> "Circle with radius ${shape.radius}"
            is Shape.Rectangle -> "Rectangle ${shape.width} x ${shape.height}"
            else -> "no class"
        }
    }

    val circle = Shape.Circle(5.0)
    val rect = Shape.Rectangle(3.0, 4.0)
    println(describeShape(circle)) // 출력: Circle with radius 5.0
    println(describeShape(rect))   // 출력: Rectangle 3.0 x 4.0

    // ========== 5) Enum Class (열거형 클래스) ==========
    val c = Color.GREEN
    println("color = $c")          // 출력: color = GREEN
    println("rgb = ${c.rgb}")      // 출력: rgb = 65280

    // 반복(iterate) 예시
    for (color in Color.values()) {
        println("${color.name} -> ${color.rgb}")
    }
    /*
    실제 출력:
    RED -> 16711680
    GREEN -> 65280
    BLUE -> 255
    */

    println("done") // 출력: done
}
