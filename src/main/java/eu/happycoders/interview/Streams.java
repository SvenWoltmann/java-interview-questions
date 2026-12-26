package eu.happycoders.interview;

import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** Lambdas, streams, and Optional. */
public class Streams {

  static void main() {
    lazy();
    flatMap();
    toList();
    grouping();
    orElse();
  }

  private static void lazy() {
    IO.println("--- lazy evaluation");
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
    IO.println("--- map() and flatMap()");
    List<String> lines = List.of("to be", "or not");

    List<List<String>> nested = lines.stream().map(line -> List.of(line.split(" "))).toList();
    List<String> flat = lines.stream().flatMap(line -> Stream.of(line.split(" "))).toList();

    IO.println(nested);
    IO.println(flat);
  }

  private static void toList() {
    IO.println("--- toList()");
    IO.println(Stream.of("to", null).toList());
    try {
      Stream.of("to", null).collect(Collectors.toUnmodifiableList());
    } catch (NullPointerException _) {
      IO.println("NullPointerException");
    }
    try {
      Stream.of("to").toList().add("be");
    } catch (UnsupportedOperationException _) {
      IO.println("UnsupportedOperationException");
    }
  }

  private static void grouping() {
    IO.println("--- groupingBy()");
    List<String> words = List.of("to", "be", "or", "not", "to", "be");
    Map<Integer, List<String>> byLength = words.stream().collect(groupingBy(String::length));
    Map<String, Long> counts =
        words.stream().collect(groupingBy(word -> word, TreeMap::new, counting()));
    IO.println(byLength);
    IO.println(counts);
  }

  private static void orElse() {
    IO.println("--- orElse() and orElseGet()");
    Optional<String> name = Optional.of("Duke");
    IO.println(name.orElse(loadDefault()));
    IO.println(name.orElseGet(() -> loadDefault()));
  }

  static String loadDefault() {
    IO.println("loadDefault() called");
    return "unknown";
  }
}
