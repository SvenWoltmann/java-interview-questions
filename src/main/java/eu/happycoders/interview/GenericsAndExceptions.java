package eu.happycoders.interview;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Generics and exceptions. */
public class GenericsAndExceptions {

  static void main() throws IOException {
    erasure();
    wildcards();
    IO.println("--- return in finally");
    IO.println(value());
    copyFile();
    suppressed();
  }

  private static void erasure() {
    IO.println("--- type erasure");
    ArrayList<String> names = new ArrayList<>();
    names.add("Ada");
    String name = names.get(0); // in the bytecode: (String) names.get(0)
    IO.println(name);

    ArrayList<Integer> numbers = new ArrayList<>();
    IO.println(names.getClass());
    IO.println(numbers.getClass());

    Object object = names;
    IO.println(object instanceof List<?>);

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
    IO.println("--- wildcards");
    List<Integer> integers = List.of(1, 2, 3);
    List<Number> numbers = new ArrayList<>();
    copy(integers, numbers);
    IO.println(numbers);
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

  private static void copyFile() throws IOException {
    IO.println("--- try-with-resources");
    Path source = Files.createTempFile("source", ".txt");
    Path target = Files.createTempFile("target", ".txt");
    Files.writeString(source, "Hello");
    copy(source, target);
    IO.println(Files.readString(target));
    Files.delete(source);
    Files.delete(target);
  }

  static void copy(Path source, Path target) throws IOException {
    try (BufferedReader reader = Files.newBufferedReader(source);
        BufferedWriter writer = Files.newBufferedWriter(target)) {
      reader.transferTo(writer);
    }
  }

  private static void suppressed() {
    IO.println("--- suppressed exception");
    try (Connection connection = new Connection()) {
      connection.send();
    } catch (IllegalStateException e) {
      IO.println(e.getMessage());
      IO.println(e.getSuppressed()[0].getMessage());
    }
  }
}
