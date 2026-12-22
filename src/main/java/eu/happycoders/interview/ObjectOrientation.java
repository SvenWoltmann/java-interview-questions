package eu.happycoders.interview;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Questions 10 to 16: object-oriented programming. */
public class ObjectOrientation {

  static void main() {
    overloading();
    diamond();
    changedKey();
    immutableRecord();
    beforeSuper();
    IO.println("--- Question 16: singleton");
    IO.println(Configuration.INSTANCE.language());
  }

  private static void overloading() {
    IO.println("--- Question 10: overloading");
    Object value = "Java";
    print(value);
    print("Java");
    print(null);
  }

  static void print(Object value) {
    IO.println("Object");
  }

  static void print(String value) {
    IO.println("String");
  }

  interface Printer {
    default String status() {
      return "Printer ready";
    }
  }

  interface Scanner {
    default String status() {
      return "Scanner ready";
    }
  }

  static class Copier implements Printer, Scanner {
    @Override
    public String status() {
      return Printer.super.status() + ", " + Scanner.super.status();
    }
  }

  private static void diamond() {
    IO.println("--- Question 12: two default methods");
    IO.println(new Copier().status());
  }

  private static void changedKey() {
    IO.println("--- Question 14: changed key");
    List<String> key = new ArrayList<>(List.of("to", "be"));
    Map<List<String>, Integer> map = new HashMap<>();
    map.put(key, 1);

    key.add("or");
    IO.println(map.get(key));
    IO.println(map.size());
  }

  record Team(String name, List<String> members) {
    Team {
      members = List.copyOf(members);
    }
  }

  private static void immutableRecord() {
    IO.println("--- Question 15: immutable record");
    List<String> members = new ArrayList<>(List.of("Ada"));
    Team team = new Team("Core", members);
    members.add("Grace");
    IO.println(team);
  }

  static class Shape {
    Shape(int width) {}
  }

  static class Square extends Shape {
    Square(int width) {
      if (width <= 0) {
        throw new IllegalArgumentException("width must be positive");
      }
      super(width);
    }
  }

  private static void beforeSuper() {
    IO.println("--- Question 15: statements before super()");
    try {
      new Square(0);
    } catch (IllegalArgumentException e) {
      IO.println(e.getMessage());
    }
  }

  enum Configuration {
    INSTANCE;

    String language() {
      return "Java";
    }
  }
}
