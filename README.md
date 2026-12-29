# Java Interview Questions

[![Build](https://github.com/SvenWoltmann/java-interview-questions/actions/workflows/build.yml/badge.svg)](https://github.com/SvenWoltmann/java-interview-questions/actions/workflows/build.yml)
[![Maintainability Rating](https://sonarcloud.io/api/project_badges/measure?project=SvenWoltmann_java-interview-questions&metric=sqale_rating)](https://sonarcloud.io/dashboard?id=SvenWoltmann_java-interview-questions)
[![Reliability Rating](https://sonarcloud.io/api/project_badges/measure?project=SvenWoltmann_java-interview-questions&metric=reliability_rating)](https://sonarcloud.io/dashboard?id=SvenWoltmann_java-interview-questions)
[![Security Rating](https://sonarcloud.io/api/project_badges/measure?project=SvenWoltmann_java-interview-questions&metric=security_rating)](https://sonarcloud.io/dashboard?id=SvenWoltmann_java-interview-questions)

The examples from the article [65 Java Interview Questions – and Which Answers Are Outdated](https://www.happycoders.eu/java/java-interview-questions/) on HappyCoders.eu.

_(Hier geht's zum deutschen Artikel &rarr; [Java Interview Questions](https://www.happycoders.eu/de/java/java-interview-questions/))_

There is one class per topic. Each has a `main()` method that prints the outputs shown in the article:

| Class | Questions about |
|---|---|
| `Basics`, `SimpleMain` | parameters, `equals()`, the `Integer` cache, the string pool, `StringBuilder`, `main()`, character encoding |
| `ObjectOrientation` | overloading, default methods, composition, `hashCode()`, records, singletons, inner classes, reflection |
| `GenericsAndExceptions` | type erasure, wildcards, `finally`, suppressed exceptions |
| `CollectionQuestions` | `getLast()`, `TreeSet`, comparators, `ConcurrentModificationException`, views and copies |
| `Streams` | functional interfaces, counting in a lambda, lazy evaluation, `flatMap()`, `toList()`, `groupingBy()`, `mapConcurrent()`, `Optional` |
| `ConcurrencyBasics` | `start()`, race conditions, `volatile`, `tryLock()`, `wait()`, `ExecutorService`, `CompletableFuture`, virtual threads, scoped values |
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


<!-- happycoders-resources:start -->
<!-- Generated from happycoders-website-astro/data/github-readme by scripts/content/sync-github-readmes.mjs. Edit there, not here. -->

## <br>Additional Resources

### <br>Java Versions PDF Cheat Sheet

**Stay up-to-date** with the latest Java features with this **free** [PDF Cheat Sheet](https://www.happycoders.eu/java-versions/)!

[<img src="/img/java-versions-cheat-sheet-mockup.png" alt="Java Versions PDF Cheat Sheet Mockup" width="468">](https://www.happycoders.eu/java-versions/)

* Avoid lengthy research with this **concise overview of all Java versions from Java 10 to Java 27**.
* **Discover the innovative features** of each new Java version, summarized on a single page.
* **Impress your team** with your up-to-date knowledge of the latest Java version.

👉 [Download the free Java Versions PDF](https://www.happycoders.eu/java-versions/)<br>

_(Hier geht's zur deutschen Version &rarr; [Java-Versionen PDF](https://www.happycoders.eu/de/java-versionen/))_


### <br>The Big O Cheat Sheet

With this **free** [1-page PDF cheat sheet](https://www.happycoders.eu/big-o-cheat-sheet/), you'll always have the **7 most important complexity classes** at a glance.

[<img src="/img/big-o-cheat-sheet-mockup.png" alt="Big O PDF Cheat Sheet Mockup" width="304">](https://www.happycoders.eu/big-o-cheat-sheet/)

* **Always choose the most efficient data structures** and thus increase the performance of your applications.
* **Be prepared for technical interviews** and confidently present your algorithm knowledge.
* **Become a sought-after problem solver** and be known for systematically tackling complex problems.

👉 [Download the free Big O Cheat Sheet](https://www.happycoders.eu/big-o-cheat-sheet/)<br>

_(Hier geht's zur deutschen Version &rarr; [O-Notation Cheat Sheet](https://www.happycoders.eu/de/o-notation-cheat-sheet/))_


### <br>HappyCoders Newsletter
👉 Want to stay on top of modern Java?
Sign up for the [HappyCoders newsletter](https://www.happycoders.eu/newsletter/) – Modern Java: new versions & features, performance, and JVM insights – once a month.

_(Hier geht's zur deutschen Version &rarr; [HappyCoders-Newsletter deutsch](https://www.happycoders.eu/de/newsletter/))_


### <br>🇩🇪 An alle Java-Entwickler:innen, die durch fundierte Kenntnisse über Datenstrukturen besseren Code schreiben wollen

Trage dich jetzt unverbindlich auf die [Warteliste](https://www.happycoders.eu/de/mastering-data-structures-warteliste/) von „Mastering Data Structures in Java“ ein, und erhalte das beste Angebot!

[<img src="/img/mastering-data-structures-product-mockup.png" alt="Mastering Data Structures Mockup" width="640">](https://www.happycoders.eu/de/mastering-data-structures-warteliste/)

👉 [Zur Warteliste](https://www.happycoders.eu/de/mastering-data-structures-warteliste/)
<!-- happycoders-resources:end -->
