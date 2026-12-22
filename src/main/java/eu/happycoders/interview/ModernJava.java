package eu.happycoders.interview;

/** Questions 56 to 60: modern Java. */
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

  static void main() {
    IO.println("--- Question 59: pattern matching");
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
