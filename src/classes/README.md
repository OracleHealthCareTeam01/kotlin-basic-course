# Kotlin 클래스 정리

## 1. 일반 클래스 (Normal Class)

**선언**
```kotlin
class Person(val name: String, var age: Int)
```

**특징**
- 객체 생성 시 `val`/`var`로 프로퍼티 정의
- `toString()`, `equals()`, `hashCode()` 기본 제공하지 않음
- 객체 주소 출력, 참조 비교

**예시**
```kotlin
val p1 = Person("Alice", 25)
val p2 = Person("Alice", 25)

println(p1)  // Person@해시코드 (주소 출력)
p1 == p2  // false (다른 객체)
p1 === p2  // false (참조 동일성)
```

---

## 2. 데이터 클래스 (Data Class)

**선언**
```kotlin
data class DataPerson(val name: String, val age: Int)
```

**자동 제공 기능**
- `toString()` → 내용 출력
- `equals()` → 내용 비교
- `hashCode()` → 내용 기반
- `copy()` → 일부 값 변경 가능

**예시**
```kotlin
val dp1 = DataPerson("Alice", 25)
val dp2 = DataPerson("Alice", 25)

println(dp1)  // DataPerson(name=Alice, age=25)
dp1 == dp2  // true (내용 비교)
dp1 === dp2  // false (참조는 다름)

// copy 사용
val dp3 = dp1.copy(age = 26)  // DataPerson(name=Alice, age=26)
```

**사용**
- DTO(Data Transfer Object)나 값 객체(Value Object) 표현에 적합

---

## 3. Sealed Class

**선언**
```kotlin
sealed class Shape {
    data class Circle(val radius: Double) : Shape()
    data class Rectangle(val width: Double, val height: Double) : Shape()
}
```

**특징**
- 상속 가능하지만 같은 파일 내에서만 subclass 가능
- 주로 계층 구조 상태 표현에 사용
- `when`과 함께 사용 시 exhaustive check 가능 (모든 경우를 처리하지 않으면 컴파일러 경고)

**예시**
```kotlin
fun describe(shape: Shape): String = when (shape) {
    is Shape.Circle -> "반지름: ${shape.radius}"
    is Shape.Rectangle -> "너비: ${shape.width}, 높이: ${shape.height}"
    // 모든 경우를 처리하지 않으면 컴파일 에러
}
```

---

## 4. Enum Class

**선언**
```kotlin
enum class Color(val rgb: Int) {
    RED(0xFF0000),
    GREEN(0x00FF00),
    BLUE(0x0000FF)
}
```

**특징**
- 고정된 값 집합(Finite set)을 표현
- 각 enum 값은 객체, 필드나 메서드 추가 가능
- `Color.values()`로 모든 값 반복 가능
- `.name` → enum 이름
- `.ordinal` → 순서(index)

**예시**
```kotlin
val color = Color.RED
println(color.name)  // "RED"
println(color.ordinal)  // 0
println(color.rgb)  // 16711680

// 모든 값 반복
Color.values().forEach { println(it) }
```

**사용**
- 상태, 옵션, 색상, 명령 등 고정된 집합 표현

---

## 5. 클래스 비교 요약

| 클래스 종류 | `==` 비교 | `===` 비교 | 특징 |
|------------|----------|-----------|------|
| 일반 클래스 | 참조 비교 (기본 equals) | 참조 비교 | toString 기본 제공 안 함 |
| 데이터 클래스 | 내용 비교 | 참조 비교 | toString, equals, hashCode, copy 자동 생성 |
| Sealed Class | - | - | 제한된 계층 구조, when과 exhaustive check |
| Enum Class | 동일 인스턴스 비교 | 동일 인스턴스 비교 | 고정된 값 집합, name/ordinal 제공 |