# Java Interview Questions

[![Build](https://github.com/SvenWoltmann/java-interview-questions/actions/workflows/build.yml/badge.svg)](https://github.com/SvenWoltmann/java-interview-questions/actions/workflows/build.yml)
[![Maintainability Rating](https://sonarcloud.io/api/project_badges/measure?project=SvenWoltmann_java-interview-questions&metric=sqale_rating)](https://sonarcloud.io/dashboard?id=SvenWoltmann_java-interview-questions)
[![Reliability Rating](https://sonarcloud.io/api/project_badges/measure?project=SvenWoltmann_java-interview-questions&metric=reliability_rating)](https://sonarcloud.io/dashboard?id=SvenWoltmann_java-interview-questions)
[![Security Rating](https://sonarcloud.io/api/project_badges/measure?project=SvenWoltmann_java-interview-questions&metric=security_rating)](https://sonarcloud.io/dashboard?id=SvenWoltmann_java-interview-questions)

The examples from the article [Java Interview Questions: Welche Antworten veraltet sind](https://www.happycoders.eu/de/java/java-interview-questions/) on HappyCoders.eu.

There is one class per topic. Each has a `main()` method that prints the outputs shown in the article:

| Class | Questions about |
|---|---|
| `Basics`, `SimpleMain` | parameters, `equals()`, the `Integer` cache, the string pool, `main()` |
| `ObjectOrientation` | overloading, default methods, `hashCode()`, records, singletons |
| `GenericsAndExceptions` | type erasure, wildcards, `finally`, suppressed exceptions |
| `CollectionQuestions` | `getLast()`, `TreeSet`, comparators, `ConcurrentModificationException`, views and copies |
| `Streams` | lazy evaluation, `flatMap()`, `toList()`, `groupingBy()`, `Optional` |
| `ConcurrencyBasics` | `start()`, race conditions, `wait()`, `CompletableFuture`, virtual threads, scoped values |
| `PinningDemo` | `synchronized` in virtual threads, before and after JEP 491 |
| `ModernJava` | sealed interfaces, records, pattern matching |

## Running the examples

The classes need Java 25 or later:

```bash
mvn compile
java -cp target/classes eu.happycoders.interview.Basics
```

`PinningDemo` also runs on Java 21. To compare two JDKs, start it from its source file with each of them:

```bash
java -Djdk.virtualThreadScheduler.parallelism=1 \
     -Djdk.virtualThreadScheduler.maxPoolSize=1 \
     src/main/java/eu/happycoders/interview/PinningDemo.java
```
