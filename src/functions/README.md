# Kotlin 함수 정리

## 1. 일반 함수 (Normal Functions)

**기본 구조**
```kotlin
fun 함수이름(매개변수): 반환타입 {
    return 반환값
}
```

**예시**
```kotlin
fun add(a: Int, b: Int): Int {
    return a + b
}
```

**특징**
- 이름이 있어 재사용 가능
- 입력값과 반환값이 명확
- 기본값(default) 매개변수 지원
- Named argument 사용 가능

**기본값 매개변수**
```kotlin
fun greet(name: String = "Guest") {
    println("Hello, $name!")
}

greet()  // "Hello, Guest!"
greet("Alice")  // "Hello, Alice!"
```

---

## 2. 확장 함수 (Extension Functions)

이미 존재하는 클래스에 새 함수 추가 가능

**기본 구조**
```kotlin
fun 클래스이름.함수이름(...) {
    // 구현
}
```

**예시**
```kotlin
fun String.shout(): String {
    return this.uppercase() + "!"
}

"hello".shout()  // "HELLO!"
```

**장점**
- 클래스 정의를 수정하지 않아도 됨
- 표준 라이브러리에서 많이 사용 (`uppercase()`, `filter()`, `map()` 등)

---

## 3. 람다 함수 (Lambda Functions)

익명 함수: 이름 없음, 변수에 할당하거나 인자로 전달

**기본 구조**
```kotlin
{ 매개변수 -> 수행 코드 }
```

**예시**
```kotlin
val multiply = { x: Int, y: Int -> x * y }
multiply(3, 4)  // 12
```

**특징**
- 마지막 식이 반환값
- 컬렉션 처리 시 자주 사용 (`filter`, `map`, `forEach`)
- 단일 매개변수이면 `it` 사용 가능

**컬렉션과 함께 사용**
```kotlin
val numbers = listOf(1, 2, 3, 4, 5)

// filter
numbers.filter { it > 3 }  // [4, 5]

// map
numbers.map { it * 2 }  // [2, 4, 6, 8, 10]

// forEach
numbers.forEach { println(it) }
```

**고차함수(Higher-Order Function)와 조합**
```kotlin
fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
    return operation(a, b)
}

calculate(5, 3) { x, y -> x + y }  // 8
calculate(5, 3) { x, y -> x * y }  // 15
```

---

## Null 체크 관련 최신 패턴

람다 안에서도 `?.let` 또는 `?:`를 통해 null 안전하게 처리
```kotlin
val nullableString: String? = null

nullableString?.let {
    println(it.uppercase())
} ?: println("null value")

// 출력: null value
```

**컬렉션과 결합**
```kotlin
val names: List<String?> = listOf("Alice", null, "Bob")

names.forEach { name ->
    name?.let {
        println(it.uppercase())
    } ?: println("null 발견")
}
```