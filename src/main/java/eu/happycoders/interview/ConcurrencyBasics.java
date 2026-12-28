package eu.happycoders.interview;

import java.time.Duration;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/** Concurrency. */
public class ConcurrencyBasics {

  static void main() throws InterruptedException, ExecutionException {
    startAndRun();
    raceCondition();
    stopFlag();
    tryLock();
    waitLoop();
    executorService();
    completableFuture();
    virtualThreads();
    scopedValue();
  }

  private static void startAndRun() throws InterruptedException {
    IO.println("--- start() and run()");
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
    IO.println("--- race condition");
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

  static class Worker implements Runnable {
    private volatile boolean stopped;

    void stop() {
      stopped = true;
    }

    @Override
    public void run() {
      while (!stopped) {
        // work
      }
    }
  }

  private static void stopFlag() throws InterruptedException {
    IO.println("--- volatile stop flag");
    Worker worker = new Worker();
    Thread thread = Thread.ofPlatform().start(worker);
    Thread.sleep(100);
    worker.stop();
    thread.join();
    IO.println("stopped");
  }

  static class Account {
    private final Lock lock = new ReentrantLock();
    private int balance;

    boolean deposit(int amount) throws InterruptedException {
      if (!lock.tryLock(1, TimeUnit.SECONDS)) {
        return false;
      }
      try {
        balance += amount;
        return true;
      } finally {
        lock.unlock();
      }
    }
  }

  private static void tryLock() throws InterruptedException {
    IO.println("--- tryLock() with a timeout");
    Account account = new Account();
    IO.println(account.deposit(100));

    account.lock.lock();
    try {
      Thread thread =
          Thread.ofPlatform()
              .start(
                  () -> {
                    try {
                      IO.println(account.deposit(100));
                    } catch (InterruptedException _) {
                      Thread.currentThread().interrupt();
                    }
                  });
      thread.join();
    } finally {
      account.lock.unlock();
    }
    IO.println(account.balance);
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
    IO.println("--- wait() in a loop");
    Mailbox mailbox = new Mailbox();
    Thread.ofVirtual().start(() -> mailbox.put("Hello"));
    IO.println(mailbox.take());
  }

  private static void executorService() throws InterruptedException, ExecutionException {
    IO.println("--- ExecutorService");
    try (ExecutorService executor = Executors.newFixedThreadPool(2)) {
      Future<Integer> first = executor.submit(() -> "to be".length());
      Future<Integer> second = executor.submit(() -> "or not".length());
      IO.println(first.get() + second.get());
    }
  }

  private static void completableFuture() {
    IO.println("--- CompletableFuture");
    CompletableFuture<Integer> price = CompletableFuture.supplyAsync(() -> 40);
    CompletableFuture<Integer> shipping = CompletableFuture.supplyAsync(() -> 5);

    CompletableFuture<String> total =
        price.thenCombine(shipping, Integer::sum).thenApply(sum -> "Total: " + sum);

    IO.println(total.join());
  }

  private static void virtualThreads() {
    IO.println("--- virtual threads");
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
    IO.println("--- scoped value");
    ScopedValue.where(USER, "Ada").run(() -> IO.println(USER.get()));
    IO.println(USER.isBound());
  }
}
