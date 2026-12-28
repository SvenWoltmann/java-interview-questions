package eu.happycoders.interview;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** Java basics. */
public class Basics {

  static void main() throws IOException {
    passByValue();
    equality();
    integerCache();
    stringPool();
    concatenation();
    charset();
  }

  private static void passByValue() {
    IO.println("--- pass by value");
    List<String> words = new ArrayList<>(List.of("to", "be"));
    change(words);
    IO.println(words);
    replace(words);
    IO.println(words);
  }

  static void change(List<String> list) {
    list.add("or");
  }

  static void replace(List<String> list) {
    list = List.of("question");
  }

  private static void equality() {
    IO.println("--- == and equals()");
    String a = new String("Java");
    String b = new String("Java");
    IO.println(a == b);
    IO.println(a.equals(b));
  }

  private static void integerCache() {
    IO.println("--- Integer cache");
    Integer a = 127;
    Integer b = 127;
    IO.println(a == b);

    Integer c = 128;
    Integer d = 128;
    IO.println(c == d);
    IO.println(c.equals(d));
  }

  private static void stringPool() {
    IO.println("--- string pool");
    String a = "Java";
    String b = "Java";
    String c = new String("Java");
    IO.println(a == b);
    IO.println(a == c);
    IO.println(a == c.intern());
  }

  private static void concatenation() {
    IO.println("--- concatenation in a loop");
    List<String> words = List.of("to", "be", "or", "not");

    String slow = "";
    for (String word : words) {
      slow += word + " ";
    }

    StringBuilder builder = new StringBuilder();
    for (String word : words) {
      builder.append(word).append(" ");
    }
    String fast = builder.toString();

    IO.println(slow.equals(fast));
  }

  private static void charset() throws IOException {
    IO.println("--- Character encoding of a file");
    IO.println(Charset.defaultCharset());

    Path file = Files.createTempFile("interview", ".txt");
    try {
      Files.writeString(file, "Käse", StandardCharsets.ISO_8859_1);
      try (BufferedReader reader = new BufferedReader(new FileReader(file.toFile()))) {
        IO.println(reader.readLine());
      }
      IO.println(Files.readString(file, StandardCharsets.ISO_8859_1));
      IO.println(Files.readString(file));
    } catch (MalformedInputException e) {
      IO.println(e);
    } finally {
      Files.delete(file);
    }
  }
}
