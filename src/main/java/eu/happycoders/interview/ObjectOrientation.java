package eu.happycoders.interview;

import java.lang.reflect.Field;
import java.lang.reflect.InaccessibleObjectException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Object-oriented programming. */
public class ObjectOrientation {

  static void main() {
    overloading();
    diamond();
    changedKey();
    immutableRecord();
    beforeSuper();
    IO.println("--- singleton");
    IO.println(Configuration.INSTANCE.language());
    IO.println(Settings.getInstance().language());
    nestedClasses();
    reflection();
  }

  private static void overloading() {
    IO.println("--- overloading");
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
    IO.println("--- two default methods");
    IO.println(new Copier().status());
  }

  private static void changedKey() {
    IO.println("--- changed key");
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
    IO.println("--- immutable record");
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
    IO.println("--- statements before super()");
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

  static class Settings {
    private static final Settings INSTANCE = new Settings();

    private Settings() {}

    static Settings getInstance() {
      return INSTANCE;
    }

    String language() {
      return "Java";
    }
  }

  static class Order {
    private final String customer;

    Order(String customer) {
      this.customer = customer;
    }

    class Item {
      static Item parse(Order order, String product) {
        return order.new Item(product);
      }

      final String product;

      Item(String product) {
        this.product = product;
      }

      String label() {
        return product + " for " + customer;
      }
    }
  }

  private static void nestedClasses() {
    IO.println("--- Static method in an inner class");
    IO.println(Order.Item.parse(new Order("Ada"), "Book").label());
  }

  static class Account {
    private final int balance = 100;
  }

  private static void reflection() {
    IO.println("--- Reflection and private fields");
    try {
      Field balance = Account.class.getDeclaredField("balance");
      balance.setAccessible(true);
      IO.println(balance.get(new Account()));

      Field value = String.class.getDeclaredField("value");
      value.setAccessible(true);
    } catch (ReflectiveOperationException | InaccessibleObjectException e) {
      IO.println(e.getClass().getSimpleName());
    }
  }
}
