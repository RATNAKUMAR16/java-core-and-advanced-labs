package io.github.ratnakumar16.labs.advanced;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public final class ConcurrencyLab {
    public static int sumSquaresParallel(List<Integer> numbers, int threads) throws InterruptedException, ExecutionException {
        try (ExecutorService pool = Executors.newFixedThreadPool(Math.max(1, threads))) {
            List<Future<Integer>> futures = new ArrayList<>();
            for (int n : numbers) {
                futures.add(pool.submit(() -> n * n));
            }
            int total = 0;
            for (Future<Integer> f : futures) total += f.get();
            return total;
        }
    }

    public static int safeConcurrentIncrement(int threads, int incrementsPerThread) throws InterruptedException {
        AtomicInteger counter = new AtomicInteger(0);
        CountDownLatch done = new CountDownLatch(threads);
        try (ExecutorService pool = Executors.newFixedThreadPool(threads)) {
            for (int i = 0; i < threads; i++) {
                pool.submit(() -> {
                    for (int j = 0; j < incrementsPerThread; j++) counter.incrementAndGet();
                    done.countDown();
                });
            }
            done.await();
        }
        return counter.get();
    }
}
