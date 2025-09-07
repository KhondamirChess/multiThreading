package org.example;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class DataProcessor {
    private final ExecutorService executor;
    private final Map<String, Future<Integer>> taskResults;
    private final AtomicInteger taskCounter;
    private AtomicInteger activeTaskCounter;


    public DataProcessor(int threadCount) {
        this.activeTaskCounter = new AtomicInteger(0);
        this.executor = Executors.newSingleThreadExecutor();
        this.taskResults = new ConcurrentHashMap<>();
        this.taskCounter = new AtomicInteger(1);
    }

    public void submitTask(List<Integer> numbers){
        String taskName = "task " + taskCounter.getAndIncrement();
        CalculateSumTask task = new CalculateSumTask(numbers, taskName,activeTaskCounter);
        Future<Integer> future = executor.submit(task);
        taskResults.put(taskName, future);
    }

    public Optional<Integer> getTaskResult(String taskName) {
        Future<Integer> future = taskResults.get(taskName);
        if (future == null) {
            return Optional.empty();
        }
        if (!future.isDone()) {
            return Optional.empty();
        }
        try {
            return Optional.ofNullable(future.get());
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    public int getActiveTaskCount() {
        return activeTaskCounter.get();
    }

    public void shutdown() {
        executor.shutdown();
        try {
            boolean isTerminated = executor.awaitTermination(10, TimeUnit.MILLISECONDS);
            if (!isTerminated) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            throw new RuntimeException(e);
        }
    }


}
