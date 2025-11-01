# Kotlin 학습 자료

Kotlin 기본 문법부터 고급 개념까지 단계별로 학습할 수 있는 예제 코드 모음입니다.

## 실행 방법

이 저장소의 코드는 별도의 설치 없이 바로 실행할 수 있습니다.

1. [Kotlin Playground](https://play.kotlinlang.org/)에 접속
2. 실행 해보고자 하는 디렉토리에 있는 `Main.kt` 파일의 코드를 복사
3. Playground에 붙여넣기
4. 우측 상단의 **Run** 버튼 클릭

## 학습 순서

아래 순서대로 학습하면 Kotlin의 기본부터 심화까지 체계적으로 익힐 수 있습니다.

| 순서 | 디렉토리       | 주요 내용 | 설명 |
|------|------------|-----------|------|
| 1 | `basics/`  | 변수, 타입, 연산자 | val/var, 기본 타입, 산술/비교/논리 연산자, 문자열 템플릿 |
| 2 | `nullcheck` | Null 안전성 | toIntOrNull(), 안전한 호출(?.), Elvis(??), let, !! 연산자 |
| 3 | `if_else_when/` | 제어문 | if-else, when, try-catch-finally, rethrow |
| 4 | `arrays_loops/` | 배열과 컬렉션 | Array, List, MutableList, 반복문, 범위(ranges) |
| 5 | `functions/` | 함수 | 일반 함수, 확장 함수, 람다, 고차 함수 |
| 6 | `classes/` | 클래스 | 일반 클래스, 데이터 클래스, Sealed Class, Enum Class |

## 각 디렉토리 상세 설명 및 순서 (src/)

### basic
- 변수 선언 (val, var)
- 기본 타입 (Int, Long, Double, Float, String)
- 타입 추론 및 명시적 타입 선언
- 산술/비교/논리 연산자

### nullcheck
- `toIntOrNull()` 안전한 파싱
- Null 체크 (`if (x != null)`)
- 안전한 호출 연산자 (`?.`)
- Elvis 연산자 (`?:`)
- `let` 블록
- Non-null assertion (`!!`) 주의사항

### if_else_when
- `if-else` (문과 식)
- `when` (switch 강화판)
- `try-catch-finally` (식으로 사용)
- 예외 재던짐 (rethrow)

### arrays_loops
- 배열 (`intArrayOf`, `size`, `lastIndex`)
- `getOrNull()` 안전한 접근
- `List`와 `MutableList`
- 반복문 (for, forEach, while)
- 범위와 step, downTo

### functions
- 일반 함수 (기본값, named argument)
- 확장 함수 (Extension Functions)
- 람다 함수
- 고차 함수 (Higher-Order Functions)

### classes
- 일반 클래스
- 데이터 클래스 (toString, equals, copy 자동 생성)
- Sealed Class (제한된 계층 구조)
- Enum Class (고정된 값 집합)

## 추가 학습 자료

- [Kotlin 공식 문서](https://kotlinlang.org/docs/home.html)
- [시청한 유튜브 영상](http://youtube.com/watch?v=dzUc9vrsldM&t=10205s)