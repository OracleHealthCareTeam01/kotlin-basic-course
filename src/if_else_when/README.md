# Kotlin 제어 흐름 정리

## 1. `if - else`

`if`는 문(statement)과 식(expression) 둘 다 사용 가능

**문으로 사용** (분기해서 부수효과 실행)
```kotlin
if (condition) {
    println("true")
} else {
    println("false")
}
```

**식으로 사용** (값을 반환해 변수에 할당)
```kotlin
val x = if (condition) "yes" else "no"
```

**블록 사용 시 마지막 표현식이 반환값**
```kotlin
val max = if (a > b) {
    println("a is bigger")
    a  // 반환값
} else {
    println("b is bigger")
    b  // 반환값
}
```

- 장점: 삼항 연산자(`?:`)가 없는 Kotlin에서 `if`를 값으로 쓰는 패턴이 자주 사용됨

---

## 2. `when`

`switch`의 강화판

**기본 사용**
```kotlin
when (x) {
    1 -> println("one")
    2, 3 -> println("two or three")
    in 4..10 -> println("4부터 10까지")
    in list -> println("리스트에 포함")
    is String -> println("문자열 타입")
    else -> println("기타")
}
```

**식으로 사용** (값 반환)
```kotlin
val result = when (x) {
    1 -> "one"
    2 -> "two"
    else -> "other"
}
```

**조건식으로 사용** (if-else if 체인처럼)
```kotlin
when {
    x > 0 -> println("양수")
    x < 0 -> println("음수")
    else -> println("0")
}
```

- 값 매칭(리터럴), 여러 값(쉼표 분리), 범위(`in`), 컬렉션 포함(`in`), 타입 체크(`is`) 등 다양한 패턴 매칭 가능
- statement/expression 둘 다 가능

---

## 3. `try / catch / finally`

`try`는 식(expression)으로 사용 가능

**기본 사용**
```kotlin
try {
    // 위험한 코드
} catch (e: NumberFormatException) {
    // 특정 예외 처리
} catch (e: Exception) {
    // 일반 예외 처리
} finally {
    // 항상 실행 (정리작업)
}
```

**식으로 사용** (값 반환)
```kotlin
val result = try {
    "123".toInt()
} catch (e: NumberFormatException) {
    0
}
```

- `catch` 블록 여러 개 가능 (특정 예외 타입부터 먼저 처리)
- `finally`는 항상 실행

**권장 스타일**
- 예외가 자주 발생하는 흐름: `toIntOrNull()` 같은 안전한 API 사용 (예외 대신 null 반환) → 더 간결하고 성능 좋음
- 외부 라이브러리/IO 등에서 예외만 던지는 경우: `try/catch`로 적절히 처리

---

## 4. rethrow (재던짐)

`catch`에서 예외를 잡았지만 처리 불가능할 때 다시 던지기
```kotlin
try {
    // 코드
} catch (e: Exception) {
    println("에러 로그: ${e.message}")
    throw e  // 재던짐 (스택트레이스 유지)
}
```

**wrapping도 가능**
```kotlin
throw RuntimeException("커스텀 메시지", e)
```

- 원본 예외를 던지는 것이 권장 (스택트레이스 유지)
- 로그 후 호출자에게 전파

---

## 5. null 처리 팁 (제어 흐름과 결합)

**safe-call `?.` + Elvis `?:`** (가장 흔한 패턴)
```kotlin
val len = s?.length ?: -1  // null이면 -1 반환
```

**`?.let { ... }`** (null이 아닐 때만 블록 실행)
```kotlin
s?.let {
    // 여기서 it은 non-null
    println(it.length)
}
```

**`!!`는 최후의 수단**
- 절대 null 아님을 보장할 수 있을 때만 사용
- 보통 권장하지 않음

**예외 vs null-return**
- `toIntOrNull()` 같은 함수는 예외 대신 null 반환
- `try/catch`를 피할 수 있어 성능/가독성에서 유리