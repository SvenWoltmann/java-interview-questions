package eu.happycoders.interview;

/** Modern Java. */
public class ModernJava {

  sealed interface Payment permits Card, Invoice, Cash {}

  record Card(String number) implements Payment {}

  record Invoice(String customer, int days) implements Payment {}

  record Cash() implements Payment {}

  static String describe(Payment payment) {
    return switch (payment) {
      case Card(String number) -> "Card " + number;
      case Invoice(String customer, int days) when days > 30 -> customer + " pays late";
      case Invoice(String customer, _) -> customer + " pays by invoice";
      case Cash() -> "Cash";
    };
  }

  record Point(int x, int y) {}

  private static void records() {
    IO.println("--- record");
    Point point = new Point(3, 4);
    IO.println(point.x());
    IO.println(point);
    IO.println(point.equals(new Point(3, 4)));
  }

  static void main() {
    records();

    IO.println("--- pattern matching");
    IO.println(describe(new Card("1234")));
    IO.println(describe(new Invoice("Ada", 60)));
    IO.println(describe(new Invoice("Grace", 14)));

    Object value = "Java";
    if (value instanceof String) {
      String text = (String) value;
      IO.println(text.length());
    }
    if (value instanceof String text) {
      IO.println(text.length());
    }
  }
}
