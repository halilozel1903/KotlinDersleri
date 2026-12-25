# Kotlin Lessons (Kotlin Dersleri)

[![CI](https://github.com/halilozel1903/KotlinDersleri/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/KotlinDersleri/actions/workflows/ci.yml)
[![Kotlin 2.5.0](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?logo=kotlin&logoColor=white)](gradle/libs.versions.toml)
[![JDK 21](https://img.shields.io/badge/JDK-21-437291)](build.gradle.kts)

Eight short Kotlin lessons for people who are new to programming and read Turkish. Each lesson is one file with Turkish comments and output that you can run on its own.

## Quick start

You need [JDK 21](https://adoptium.net/) or newer. The wrapper downloads Gradle and Kotlin.

```bash
git clone https://github.com/halilozel1903/KotlinDersleri.git
cd KotlinDersleri
./gradlew -q runLesson -Plesson=NullSafety
```

```text
Soyadı uzunluğu: 4
İsim uzunluğu: 5
Olmayan isim uzunluğu: null
Olmayan isim: bilinmiyor
Büyük harfle: HALIL
!! null değerde hata fırlattı
```

You can also open the project in IntelliJ IDEA and press the run arrow next to any `main()`.

## Lessons

Follow them from top to bottom. The value for `-Plesson=` is the file name without `.kt`.

| # | Lesson | What you learn |
|---|--------|----------------|
| 1 | [HelloWorld](src/main/kotlin/HelloWorld.kt) | The first program, `println` and `print` |
| 2 | [Variables](src/main/kotlin/Variables.kt) | `var`, `val`, naming rules, type inference |
| 3 | [DataTypes](src/main/kotlin/DataTypes.kt) | Numbers, `Boolean`, `Char`, `String`, arrays, conversion |
| 4 | [StringTemplates](src/main/kotlin/StringTemplates.kt) | `$name`, `${expression}`, multiline strings |
| 5 | [WhenExpressions](src/main/kotlin/WhenExpressions.kt) | `when` with values, ranges and conditions |
| 6 | [Ranges](src/main/kotlin/Ranges.kt) | `..`, `until`, `downTo`, `step`, loops |
| 7 | [BasicCollections](src/main/kotlin/BasicCollections.kt) | `listOf`, `mutableListOf`, `setOf`, `mapOf` |
| 8 | [NullSafety](src/main/kotlin/NullSafety.kt) | Nullable types, `?.`, `?:`, `!!` and why to avoid it |

## Tests

```bash
./gradlew build
```

[LessonsTest](src/test/kotlin/LessonsTest.kt) runs every lesson and checks what it prints, so the lessons always match what they teach. GitHub Actions does the same for each change.

## Where to go next

- [LearnKotlinProgramming](https://github.com/halilozel1903/LearnKotlinProgramming): the basics again in English, with more topics
- [KotlinObjectOrientedProgramming](https://github.com/halilozel1903/KotlinObjectOrientedProgramming): classes, interfaces and delegation
- [KotlinTutorials](https://github.com/halilozel1903/KotlinTutorials): from the basics to coroutines and serialization
- [Kotlin documentation](https://kotlinlang.org/docs/home.html)

## Support

If these lessons help you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).
