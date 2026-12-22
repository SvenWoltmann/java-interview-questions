package eu.happycoders.interview;

import java.time.Duration;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/** Questions 39 to 48: concurrency. */
public class ConcurrencyBasics {

  static void main() throws InterruptedException {
    startAndRun();
    raceCondition();
    waitLoop();
    completableFuture();
    virtualThreads();
    scopedValue();
  }

  private static void startAndRun() throws InterruptedException {
    IO.println("--- Question 39: start() and run()");
    Runnable task = () -> IO.println(Thread.currentThread().getName());
    Thread thread = new Thread(task, "worker");
    thread.run();
    thread.start();
    thread.join();
  }

  static class Counter {
    int plain;
    final AtomicInteger atomic = new AtomicInteger();
  }

  private static void raceCondition() throws InterruptedException {
    IO.println("--- Question 40: race condition");
    Counter counter = new Counter();
    Runnable task =
        () -> {
          for (int i = 0; i < 1_000_000; i++) {
            counter.plain++;
            counter.atomic.incrementAndGet();
          }
        };
    Thread first = Thread.ofPlatform().start(task);
    Thread second = Thread.ofPlatform().start(task);
    first.join();
    second.join();
    IO.println("plain: " + counter.plain);
    IO.println("atomic: " + counter.atomic.get());
  }

  static class Mailbox {
    private final Queue<String> messages = new ArrayDeque<>();

    synchronized void put(String message) {
      messages.add(message);
      notifyAll();
    }

    synchronized String take() throws InterruptedException {
      while (messages.isEmpty()) {
        wait();
      }
      return messages.remove();
    }
  }

  private static void waitLoop() throws InterruptedException {
    IO.println("--- Question 44: wait() in a loop");
    Mailbox mailbox = new Mailbox();
    Thread.ofVirtual().start(() -> mailbox.put("Hello"));
    IO.println(mailbox.take());
  }

  private static void completableFuture() {
    IO.println("--- Question 46: CompletableFuture");
    CompletableFuture<Integer> price = CompletableFuture.supplyAsync(() -> 40);
    CompletableFuture<Integer> shipping = CompletableFuture.supplyAsync(() -> 5);

    CompletableFuture<String> total =
        price.thenCombine(shipping, Integer::sum).thenApply(sum -> "Total: " + sum);

    IO.println(total.join());
  }

  private static void virtualThreads() {
    IO.println("--- Question 47: virtual threads");
    long start = System.nanoTime();
    try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
      for (int i = 0; i < 10_000; i++) {
        executor.submit(
            () -> {
              Thread.sleep(Duration.ofSeconds(1));
              return null;
            });
      }
    }
    IO.println((System.nanoTime() - start) / 1_000_000 + " ms");
  }

  private static final ScopedValue<String> USER = ScopedValue.newInstance();

  private static void scopedValue() {
    IO.println("--- Question 48: scoped value");
    ScopedValue.where(USER, "Ada").run(() -> IO.println(USER.get()));
    IO.println(USER.isBound());
  }
}
