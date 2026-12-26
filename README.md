# Kotlin Examples

[![CI](https://github.com/halilozel1903/Kotlin-YazilimCenneti/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/Kotlin-YazilimCenneti/actions/workflows/ci.yml)

The Kotlin operator examples used in the blog posts on __Software Heaven__ (Yazılım Cenneti). Folder and package names are in Turkish, as in the posts.

<img src="docs/screenshots/output.png" width="562" alt="Terminal with the output of ./gradlew -q arithmetic">

## Examples

| Topic | Source | Run |
| --- | --- | --- |
| Arithmetic operators | [AritmetikOperatorler.kt](src/AritmetikOperator/AritmetikOperatorler.kt) | `./gradlew arithmetic` |
| Assignment operators | [AtamaOperatorleri.kt](src/AtamaOperator/AtamaOperatorleri.kt) | `./gradlew assignment` |
| Increment and decrement | [ArttirmaAzaltmaOperatoru.kt](src/ArttırmaveAzaltmaOperator/ArttirmaAzaltmaOperatoru.kt) | `./gradlew increment` |
| Comparison operators | [KarsilastirmaOperatorleri.kt](src/KarsilastirmaOperator/KarsilastirmaOperatorleri.kt) | `./gradlew comparison` |
| Logical AND | [AndOperator.kt](src/MantıksalOperator/AndOperator.kt) | `./gradlew and` |
| Logical OR | [OrOperator.kt](src/MantıksalOperator/OrOperator.kt) | `./gradlew or` |
| Logical NOT | [NotOperator.kt](src/MantıksalOperator/NotOperator.kt) | `./gradlew not` |

## Requirements

JDK 21. The Gradle wrapper downloads Gradle 9.9.4 and Kotlin 2.5.0. You can also open the folder in IntelliJ IDEA and press the run icon next to any `main` function.

`./gradlew build` compiles and runs every example.

## License

MIT. See [LICENSE](LICENSE).
