package eu.happycoders.interview;

import java.util.ArrayList;
import java.util.List;

/** Questions 17 to 21: generics and exceptions. */
public class GenericsAndExceptions {

  static void main() {
    erasure();
    wildcards();
    IO.println("--- Question 20: return in finally");
    IO.println(value());
    suppressed();
  }

  private static void erasure() {
    IO.println("--- Question 17: type erasure");
    List<String> words = new ArrayList<>();
    List<Integer> numbers = new ArrayList<>();
    IO.println(words.getClass() == numbers.getClass());

    Object[] array = new String[1];
    try {
      array[0] = 42;
    } catch (ArrayStoreException e) {
      IO.println(e);
    }
  }

  static <T> void copy(List<? extends T> source, List<? super T> target) {
    for (T element : source) {
      target.add(element);
    }
  }

  private static void wildcards() {
    IO.println("--- Question 18: wildcards");
    List<Integer> source = List.of(1, 2, 3);
    List<Number> target = new ArrayList<>();
    copy(source, target);
    IO.println(target);
  }

  @SuppressWarnings("finally")
  static int value() {
    try {
      return 1;
    } finally {
      return 2;
    }
  }

  static class Connection implements AutoCloseable {
    void send() {
      throw new IllegalStateException("send failed");
    }

    @Override
    public void close() {
      throw new IllegalStateException("close failed");
    }
  }

  private static void suppressed() {
    IO.println("--- Question 21: suppressed exception");
    try (Connection connection = new Connection()) {
      connection.send();
    } catch (IllegalStateException e) {
      IO.println(e.getMessage());
      IO.println(e.getSuppressed()[0].getMessage());
    }
  }
}
