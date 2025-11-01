# Kotlin Null 안전 처리 정리

## 1. `toIntOrNull()`

문자열을 Int로 파싱 시도, 실패하면 예외 대신 `null` 반환
```kotlin
"123".toIntOrNull()  // 123
"12a".toIntOrNull()  // null
```

- 부호(+-)와 숫자만 허용
- **Int 범위 초과 시 `null` 반환**
- 장점: `NumberFormatException` 걱정 없이 null 체크 흐름으로 안전하게 처리 가능

---

## 2. 명시적 NPE 체크 (`if (x != null)`)

가장 기본적인 null 체크 방법
```kotlin
if (maybe != null) {
    // 안전하게 사용
} else {
    // null 처리
}
```

- Kotlin의 **스마트 캐스트(smart cast)** 덕분에 if 블록 내부에서는 non-null 타입처럼 접근 가능
- 예: `.length` 같은 멤버 직접 호출 가능

---

## 3. 안전한 호출 `?.` + 엘비스 연산자 `?:` 조합 (가장 자주 쓰임)

**`?.` (safe call)**: 값이 null이면 표현식 전체가 null 반환
```kotlin
maybe?.toIntOrNull()
```

**`?:` (Elvis)**: 왼쪽이 null이면 오른쪽 값 사용
```kotlin
maybe?.toIntOrNull() ?: 0  // null이면 기본값 0 사용
```

- **실무 패턴**: 사용자 입력 → `toIntOrNull()` → `?:` 기본값
- 안전하고 명시적

---

## 4. `?.let { ... }` 패턴

값이 null이 아닐 때만 특정 동작 수행
```kotlin
x?.let { v ->
    // v는 non-null
}
```

- `let` 블록 내부의 `it`(또는 지정한 이름)은 non-null로 취급
- 별도의 캐스트 불필요
- 멀티스레드 환경에서 안전한 읽기 장점

---

## 5. `!!` (non-null assertion) — 주의

"절대 null 아니지?" 라고 컴파일러에 강제로 알리는 연산자
```kotlin
x!!
```

- 실제로 `x`가 null이면 즉시 `kotlin.NullPointerException` 발생
- 절대 확신이 있을 때만 사용
- **대부분의 경우 `?.` / `?:` / `let` 등 안전한 패턴 권장**
- 커뮤니티에서도 `!!` 남용 지양 권고

---

## 6. 빠르게 실패시키기 (fail-fast)

값이 반드시 필요할 때 사용
```kotlin
checkNotNull(value) { "message" }
requireNotNull(value) { "message" }
```

- null이면 즉시 예외 발생으로 문제를 빠르게 발견
- invariants(불변 조건)를 강하게 보장할 때 유용

---

## 자주 쓰이는 패턴

1. **사용자 입력을 안전히 정수로 변환**
```kotlin
val n = readLine()?.toIntOrNull() ?: 0
```

2. **null 가능 변수를 안전히 사용**
```kotlin
nullableObj?.let { doSomething(it) }
```

3. **범위 체크**
```kotlin
val age = s.toIntOrNull()
if (age != null && age in 0..120) {
    // 유효한 나이
}
```

4. **`!!`는 디버깅/레거시 코드에서만 제한적으로 사용, 새 코드에서는 피하기**