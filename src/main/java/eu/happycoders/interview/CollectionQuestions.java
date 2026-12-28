package eu.happycoders.interview;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/** Collections. */
public class CollectionQuestions {

  static void main() {
    lastElement();
    preallocatedMap();
    treeSet();
    comparator();
    concurrentModification();
    viewAndCopy();
  }

  private static void lastElement() {
    IO.println("--- last element");
    List<String> words = List.of("to", "be", "or", "not");
    IO.println(words.get(words.size() - 1));
    IO.println(words.getLast());
  }

  private static void preallocatedMap() {
    IO.println("--- HashMap for a given number of entries");
    Map<String, Integer> map = HashMap.newHashMap(100);
    IO.println(map.size());
  }

  private static void treeSet() {
    IO.println("--- HashSet and TreeSet");
    List<BigDecimal> prices = List.of(new BigDecimal("1.0"), new BigDecimal("1.00"));
    Set<BigDecimal> hashSet = new HashSet<>(prices);
    Set<BigDecimal> treeSet = new TreeSet<>(prices);
    IO.println(hashSet.size());
    IO.println(treeSet.size());
  }

  record Book(String title, int year) implements Comparable<Book> {
    @Override
    public int compareTo(Book other) {
      return title.compareTo(other.title);
    }
  }

  private static void comparator() {
    IO.println("--- Comparable and Comparator");
    List<Book> books = new ArrayList<>();
    books.add(new Book("Hamlet", 1603));
    books.add(new Book("Faust", 1808));

    Collections.sort(books);
    IO.println(books);

    Comparator<Book> byYear = Comparator.comparingInt(Book::year);
    books.sort(byYear);
    IO.println(books);

    IO.println("--- comparator with subtraction");
    Comparator<Integer> wrong = (a, b) -> a - b;
    Comparator<Integer> right = Integer::compare;
    IO.println(wrong.compare(Integer.MIN_VALUE, 1));
    IO.println(right.compare(Integer.MIN_VALUE, 1));
  }

  private static void concurrentModification() {
    IO.println("--- ConcurrentModificationException");
    List<String> words = new ArrayList<>(List.of("to", "be", "or"));
    try {
      for (String word : words) {
        if (word.equals("to")) {
          words.remove(word);
        }
      }
    } catch (ConcurrentModificationException e) {
      IO.println(e);
    }

    List<String> secondToLast = new ArrayList<>(List.of("to", "be", "or"));
    for (String word : secondToLast) {
      if (word.equals("be")) {
        secondToLast.remove(word);
      }
    }
    IO.println(secondToLast);

    List<String> correct = new ArrayList<>(List.of("to", "be", "or"));
    correct.removeIf(word -> word.equals("to"));
    IO.println(correct);
  }

  private static void viewAndCopy() {
    IO.println("--- view and copy");
    List<String> words = new ArrayList<>(List.of("to", "be"));
    List<String> view = Collections.unmodifiableList(words);
    List<String> copy = List.copyOf(words);

    words.add("or");
    IO.println(view);
    IO.println(copy);
  }
}
