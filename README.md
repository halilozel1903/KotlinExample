# Kotlin Examples

[![CI](https://github.com/halilozel1903/KotlinExample/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/KotlinExample/actions/workflows/ci.yml)

30 short programs that show the basics of Kotlin. Each file has its own `main` function, runs on its own and says in its comments what it prints.

| Topic | Examples |
| --- | --- |
| Basics | [HelloWorld](src/main/kotlin/HelloWorld.kt), [Variables](src/main/kotlin/Variables.kt), [GlobalAndLocalVariables](src/main/kotlin/GlobalAndLocalVariables.kt), [ReadInput](src/main/kotlin/ReadInput.kt), [Strings](src/main/kotlin/Strings.kt) |
| Operators | [Arithmetic](src/main/kotlin/Arithmetic.kt), [IncrementAndDecrement](src/main/kotlin/IncrementAndDecrement.kt), [OperatorPrecedence](src/main/kotlin/OperatorPrecedence.kt), [LogicalOperators](src/main/kotlin/LogicalOperators.kt) |
| Conditions | [IfElse](src/main/kotlin/IfElse.kt), [NestedIf](src/main/kotlin/NestedIf.kt), [When](src/main/kotlin/When.kt), [LetterGrade](src/main/kotlin/LetterGrade.kt) |
| Loops | [ForLoop](src/main/kotlin/ForLoop.kt), [NestedFor](src/main/kotlin/NestedFor.kt), [WhileLoop](src/main/kotlin/WhileLoop.kt), [DoWhileLoop](src/main/kotlin/DoWhileLoop.kt), [Break](src/main/kotlin/Break.kt), [Continue](src/main/kotlin/Continue.kt) |
| Functions | [Functions](src/main/kotlin/Functions.kt), [FunctionOverloading](src/main/kotlin/FunctionOverloading.kt), [AgeCalculator](src/main/kotlin/AgeCalculator.kt) |
| Collections | [Arrays](src/main/kotlin/Arrays.kt), [Lists](src/main/kotlin/Lists.kt), [Sets](src/main/kotlin/Sets.kt), [Maps](src/main/kotlin/Maps.kt) |
| Classes | [Classes](src/main/kotlin/Classes.kt), [Constructors](src/main/kotlin/Constructors.kt), [DataClasses](src/main/kotlin/DataClasses.kt), [Polymorphism](src/main/kotlin/Polymorphism.kt) |

<img src="docs/screenshots/output.png" width="562" alt="Terminal with the output of ./gradlew -q run -Pexample=Strings">

## Run

Open the project in IntelliJ IDEA or Android Studio and click the arrow next to a `main` function, or use the command line:

```sh
./gradlew run -Pexample=Strings
```

You need JDK 17 or newer. The Gradle wrapper downloads Gradle and Kotlin.

CI compiles the examples, tests the calculations and runs every program.

## Support

If this project helps you, you can [buy me a coffee](https://www.buymeacoffee.com/halilozel1903).

## License

MIT, see [LICENSE](LICENSE).
