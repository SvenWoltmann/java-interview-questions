package eu.happycoders.interview;

import java.util.ArrayList;
import java.util.List;

/** Questions 1 to 9: Java basics. */
public class Basics {

  static void main() {
    passByValue();
    equality();
    integerCache();
    stringPool();
  }

  private static void passByValue() {
    IO.println("--- Question 2: pass by value");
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
    IO.println("--- Question 3: == and equals()");
    String a = new String("Java");
    String b = new String("Java");
    IO.println(a == b);
    IO.println(a.equals(b));
  }

  private static void integerCache() {
    IO.println("--- Question 4: Integer cache");
    Integer a = 127;
    Integer b = 127;
    IO.println(a == b);

    Integer c = 128;
    Integer d = 128;
    IO.println(c == d);
    IO.println(c.equals(d));
  }

  private static void stringPool() {
    IO.println("--- Question 6: string pool");
    String a = "Java";
    String b = "Java";
    String c = new String("Java");
    IO.println(a == b);
    IO.println(a == c);
    IO.println(a == c.intern());
  }
}
