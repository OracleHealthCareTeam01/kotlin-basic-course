# Kotlin 배열과 컬렉션 정리

## 1. `intArrayOf`, `size`, `lastIndex`

**배열 생성 및 기본 속성**
```kotlin
val arr = intArrayOf(10, 20, 30)  // 원시형 IntArray 생성
arr.size  // 3 (요소 개수)
arr.lastIndex  // 2 (size - 1, 마지막 인덱스)
arr[1]  // 20 (인덱스로 접근)
```

---

## 2. 배열 인덱스 범위 초과

범위를 벗어난 접근 시 런타임 예외 발생
```kotlin
arr[10]  // ArrayIndexOutOfBoundsException 발생
```

- 실제 코드에서는 인덱스 검사 또는 `getOrNull` 사용 권장

---

## 3. `getOrNull(index)`

인덱스가 유효하면 값, 아니면 `null` 반환 (배열과 List 모두 사용 가능)
```kotlin
arr.getOrNull(10)  // null
```

**Elvis 연산자와 결합 (안전한 기본값 처리)**
```kotlin
val safe = arr.getOrNull(i) ?: defaultValue
```

---

## 4. `toIntOrNull()`

문자열 숫자 변환 시 실패하면 예외 대신 `null` 반환
```kotlin
"42".toIntOrNull()  // 42
"4a2".toIntOrNull()  // null
```

**Elvis 연산자와 결합**
```kotlin
val n = s.toIntOrNull() ?: 0
```

---

## 5. `List` — immutable vs `MutableList`

**`listOf`**: 읽기 전용 리스트 (요소 추가/삭제 불가)
```kotlin
val list = listOf(1, 2, 3)
```

**`mutableListOf`**: 변경 가능 리스트 (요소 추가/삭제 가능)
```kotlin
val mutableList = mutableListOf(1, 2, 3)
mutableList.add(4)
mutableList.removeAt(0)
```

- `List`에도 `size`, `lastIndex`, `getOrNull` 사용 가능

---

## 6. 반복문 (loops)

**요소 순회**
```kotlin
for (elem in arr) {
    println(elem)
}
```

**인덱스 순회**
```kotlin
for (i in arr.indices) {  // 0..lastIndex와 동일
    println(arr[i])
}
```

**인덱스와 값 동시 순회**
```kotlin
for ((index, value) in arr.withIndex()) {
    println("$index: $value")
}
```

**람다 스타일**
```kotlin
arr.forEach { println(it) }
arr.forEachIndexed { index, value -> println("$index: $value") }
```

**`while` 반복**
```kotlin
var i = 0
while (i < arr.size) {
    println(arr[i])
    i++
}
```

---

## 7. 범위 표현 (ranges)과 `step`, `downTo`

**기본 범위**
```kotlin
for (i in 1..5) {  // 1, 2, 3, 4, 5
    println(i)
}
```

**`step` (건너뛰기)**
```kotlin
for (i in 1..5 step 2) {  // 1, 3, 5
    println(i)
}
```

**`downTo` (역순)**
```kotlin
for (i in 5 downTo 1) {  // 5, 4, 3, 2, 1
    println(i)
}
```

---

## 8. Nullable 요소가 있는 컬렉션 다루기

`List<String?>` 처럼 각 요소 자체가 `null`일 수 있는 경우

**안전하게 처리**
```kotlin
nullableList.forEach { s ->
    s?.let {
        println(it)  // null이 아닐 때만 실행
    } ?: println("null")  // null일 때 실행
}
```

**`filterNotNull()` 사용 (null 제거 후 처리)**
```kotlin
nullableList.filterNotNull().forEach {
    println(it)  // null 아닌 요소만 순회
}
```

---

## 9. null check 관련

- 가능하면 예외보다 **null 반환 API** 사용 (`toIntOrNull`, `getOrNull`)
- 예외는 비용과 복잡성을 유발
- null 반환 API로 흐름 제어가 더 간결하고 안전함

**예시**
```kotlin
val input = readLine()
val number = input?.toIntOrNull() ?: 0
val element = arr.getOrNull(index) ?: defaultValue
```


git push test