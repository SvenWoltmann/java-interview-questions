package eu.happycoders.interview;

import java.util.concurrent.Executors;

/**
 * Question 47: does synchronized pin the carrier thread? Run it from source, so that it runs on the
 * JDKs before and after JEP 491. Start it with {@code -Djdk.virtualThreadScheduler.parallelism=1
 * -Djdk.virtualThreadScheduler.maxPoolSize=1}.
 */
public class PinningDemo {

  public static void main(String[] args) {
    long start = System.nanoTime();
    try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
      for (int i = 0; i < 20; i++) {
        executor.submit(
            () -> {
              synchronized (new Object()) {
                Thread.sleep(100);
              }
              return null;
            });
      }
    }
    System.out.println((System.nanoTime() - start) / 1_000_000 + " ms");
  }
}
