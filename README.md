# 실습과제05 — TDD 사칙연산 + 안드로이드 계산기

**모바일/웹서비스프로젝트 · 실습과제05 · 2026-12-08 기준**

이 저장소에는 두 프로젝트가 들어 있어요.

1. **`tdd_calculator/`** — 강의자료 ch04 「테스트주도개발(TDD)」 48~51페이지의 사칙연산 실습을 Python `unittest` 로 구현했어요.
2. **`CalculatorApp/`** — 같은 사칙연산을 하는 안드로이드 앱(Java)이에요. 에뮬레이터에서 실행한 화면을 함께 올렸어요.

두 프로젝트 모두 **테스트를 먼저 쓰고(red) → 코드를 써서 통과시키는(green)** 순서로 만들었어요. 그 과정은 커밋 기록에 그대로 남아 있어요.

**바로 가기** &nbsp; [1. TDD 사칙연산](#1-tdd-사칙연산-tdd_calculator) · [2. 안드로이드 계산기](#2-안드로이드-계산기-calculatorapp) · [실행 화면](#실행-화면) · [폴더 구조](#폴더-구조)

<br>

## 1. TDD 사칙연산 (`tdd_calculator/`)

### 무엇을 만들었나

강의자료의 개발 절차를 그대로 따랐어요.

| 단계 | 파일 | 내용 |
|---|---|---|
| 1. 테스트 코드 작성 | `test_FourBasicOpt.py` | `FourBasicOptTest` 클래스, 테스트 8개 (더하기·빼기·나누기·곱하기 각 2개) |
| 2. 실제 코드 작성 | `FourBasicOpt.py` | `FourBasicOpt` 클래스의 `add` · `subtract` · `divide` · `multiply` |

테스트 코드와 클래스 이름, 메서드 이름, 테스트 값은 강의자료 50페이지와 같아요.

### 0으로 나누기 (`test_divide_02`)

강의자료의 테스트 `test_divide_02` 는 `divide(100, 0)` 의 결과가 `0` 이기를 기대해요.

그런데 51페이지의 실제 코드(`return x / y`)를 그대로 쓰면 `ZeroDivisionError` 가 나서 이 테스트가 실패해요.

그래서 TDD 순서대로 처리했어요.

- **red**: `test_divide_02` 를 추가하고 `ZeroDivisionError` 로 실패하는 것을 확인
- **green**: `divide()` 에서 `y == 0` 이면 `0` 을 반환하도록 수정
- **refactor**: 클래스 docstring 추가, 전체 테스트 통과 유지

### 커밋으로 보는 TDD 진행

| 연산 | red (테스트 먼저) | green (구현) |
|---|---|---|
| 더하기 | `test_add_01`, `test_add_02` 추가 → 모듈 없음으로 실패 | `add()` 구현 → 통과 |
| 빼기 | `test_subtract_01`, `02` 추가 → 실패 | `subtract()` 구현 → 통과 |
| 나누기 | `test_divide_01` 추가 → 실패 | `divide()` 구현 → 통과 |
| 0으로 나누기 | `test_divide_02` 추가 → `ZeroDivisionError` | 0이면 0 반환 → 통과 |
| 곱하기 | `test_multiply_01`, `02` 추가 → 실패 | `multiply()` 구현 → 통과 |

`git log --oneline` 으로 전체 순서를 볼 수 있어요.

### 실행 방법

```bash
cd tdd_calculator
python3 test_FourBasicOpt.py -v
```

### 최종 콘솔 출력

8개 테스트가 모두 통과했어요 (`Ran 8 tests ... OK`). 터미널에서 직접 실행한 화면이에요.

![TDD 사칙연산 최종 콘솔 출력](screenshots/tdd_console.png)

텍스트 원본: [`screenshots/tdd_console.txt`](screenshots/tdd_console.txt)

<br>

## 2. 안드로이드 계산기 (`CalculatorApp/`)

### 무엇을 만들었나

두 수를 입력하고 **+ − × ÷** 버튼 중 하나를 누르면 결과를 보여주는 앱이에요.

- **계산 로직**: `Calculator.java` — 화면과 분리해서 JUnit 으로 바로 테스트할 수 있게 했어요.
- **화면**: `MainActivity.java` + `activity_main.xml` — 입력 칸 2개, 연산 버튼 4개, 결과 카드, 초기화 버튼
- **0으로 나누기**: `Calculator.divide()` 가 `ArithmeticException` 을 던지고, 화면은 이를 받아 빨간 글씨로 「0으로 나눌 수 없습니다」를 보여줘요.
- **빈 입력 / 잘못된 입력**: 계산하지 않고 안내 문구를 보여줘요.
- **결과 표시**: 정수면 소수점 없이(`110`), 소수면 최대 6자리까지(`3.5`) 보여줘요.

### 단위 테스트 (TDD)

Part 1 과 같은 방식으로 `CalculatorTest.java` 를 먼저 쓰고(red), `Calculator.java` 를 구현했어요(green).

| 테스트 | 확인하는 것 |
|---|---|
| `add_01`, `add_02` | 100+10=110, 100+(−10)=90 |
| `subtract_01`, `subtract_02` | 100−10=90, 100−(−10)=110 |
| `multiply_01`, `multiply_02` | 100×10=1000, 100×1=100 |
| `divide_01`, `divide_decimal` | 100÷10=10, 5÷2=2.5 |
| `divide_by_zero_throws` | 0으로 나누면 `ArithmeticException` |
| `format_*` | 결과 문자열 표시 형식 |

결과: **11개 모두 통과** ([`screenshots/android_unit_test.txt`](screenshots/android_unit_test.txt))

### 개발 환경

| 항목 | 버전 |
|---|---|
| 언어 | Java 17 (JDK 21 로 빌드) |
| Gradle / AGP | Gradle 9.4.0 (wrapper) / Android Gradle Plugin 9.1.1 |
| SDK | compileSdk 35 · targetSdk 35 · minSdk 26 |
| 실행 기기 | Android Emulator, Android 15 (API 35) arm64 |

### 실행 방법

```bash
cd CalculatorApp

# 단위 테스트
./gradlew testDebugUnitTest

# 빌드 후 에뮬레이터/기기에 설치
./gradlew installDebug
```

Android Studio 에서 `CalculatorApp/` 폴더를 열어 실행해도 돼요.

<br>

## 실행 화면

에뮬레이터(Android 15)에서 실제로 실행한 화면이에요.

| 더하기 | 빼기 | 곱하기 |
|---|---|---|
| <img src="screenshots/app_add.png" width="240" alt="100 + 10 = 110"> | <img src="screenshots/app_subtract.png" width="240" alt="100 − 110 = -10"> | <img src="screenshots/app_multiply.png" width="240" alt="12.5 × 4 = 50"> |
| 100 + 10 = **110** | 100 − 110 = **-10** | 12.5 × 4 = **50** |

| 나누기 | 0으로 나누기 |
|---|---|
| <img src="screenshots/app_divide.png" width="240" alt="7 ÷ 2 = 3.5"> | <img src="screenshots/app_divide_by_zero.png" width="240" alt="100 ÷ 0 — 0으로 나눌 수 없습니다"> |
| 7 ÷ 2 = **3.5** | 100 ÷ 0 → **0으로 나눌 수 없습니다** |

<br>

## 폴더 구조

```
lab05/
├── README.md
├── tdd_calculator/                 # Part 1: Python unittest TDD
│   ├── FourBasicOpt.py             #   실제 코드
│   └── test_FourBasicOpt.py        #   테스트 코드
├── CalculatorApp/                  # Part 2: 안드로이드 앱 (Java)
│   ├── app/src/main/java/kr/ac/khu/lab05/calculator/
│   │   ├── Calculator.java         #   사칙연산 로직
│   │   └── MainActivity.java       #   화면
│   ├── app/src/main/res/           #   레이아웃·문자열·색상
│   ├── app/src/test/java/.../CalculatorTest.java   # JUnit 단위 테스트
│   └── gradlew, build.gradle, settings.gradle
└── screenshots/
    ├── tdd_console.png / .txt      # Part 1 최종 콘솔 출력
    ├── android_unit_test.txt       # Part 2 단위 테스트 결과
    └── app_*.png                   # Part 2 실행 화면
```
