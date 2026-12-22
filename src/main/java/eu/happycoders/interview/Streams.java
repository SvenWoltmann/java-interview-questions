package eu.happycoders.interview;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** Questions 31 to 38: lambdas, streams, and Optional. */
public class Streams {

  static void main() {
    lazy();
    flatMap();
    toList();
    grouping();
    orElse();
  }

  private static void lazy() {
    IO.println("--- Question 33: lazy evaluation");
    Stream<String> stream =
        Stream.of("to", "be", "or")
            .filter(
                word -> {
                  IO.println("filter: " + word);
                  return word.startsWith("b");
                });
    IO.println("No element processed yet");
    IO.println(stream.findFirst());
    try {
      stream.findFirst();
    } catch (IllegalStateException e) {
      IO.println(e.getMessage());
    }
  }

  private static void flatMap() {
    IO.println("--- Question 34: map() and flatMap()");
    List<String> lines = List.of("to be", "or not");

    List<List<String>> nested = lines.stream().map(line -> List.of(line.split(" "))).toList();
    List<String> flat = lines.stream().flatMap(line -> Stream.of(line.split(" "))).toList();

    IO.println(nested);
    IO.println(flat);
  }

  private static void toList() {
    IO.println("--- Question 35: toList()");
    IO.println(Stream.of("to", null).toList());
    try {
      Stream.of("to", null).collect(Collectors.toUnmodifiableList());
    } catch (NullPointerException e) {
      IO.println("NullPointerException");
    }
    try {
      Stream.of("to").toList().add("be");
    } catch (UnsupportedOperationException e) {
      IO.println("UnsupportedOperationException");
    }
  }

  private static void grouping() {
    IO.println("--- Question 36: groupingBy()");
    List<String> words = List.of("to", "be", "or", "not", "to", "be");
    Map<Integer, List<String>> byLength = words.stream().collect(groupingBy(String::length));
    Map<String, Long> counts =
        words.stream().collect(groupingBy(word -> word, TreeMap::new, counting()));
    IO.println(byLength);
    IO.println(counts);
  }

  private static void orElse() {
    IO.println("--- Question 38: orElse() and orElseGet()");
    Optional<String> name = Optional.of("Duke");
    IO.println(name.orElse(loadDefault()));
    IO.println(name.orElseGet(() -> loadDefault()));
  }

  static String loadDefault() {
    IO.println("loadDefault() called");
    return "unknown";
  }
}
