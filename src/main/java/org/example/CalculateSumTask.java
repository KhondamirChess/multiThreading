package org.example;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public class CalculateSumTask implements Callable<Integer> {
    private final List<Integer> numbers;
    private final String taskName;
    private final AtomicInteger activeCounter;

    public CalculateSumTask(List<Integer> numbers, String taskName, AtomicInteger activeCounter) {
        this.numbers = numbers;
        this.taskName = taskName;
        this.activeCounter = activeCounter;
    }

    @Override
    public Integer call() throws Exception {
        String threadName = Thread.currentThread().getName();
        activeCounter.incrementAndGet();
        System.out.println(taskName + " название таска\n" + "имя потока " + threadName);
        try {
            Thread.sleep(2000);
            int sum = 0;
            for (int num: numbers){
                sum += num;
            }
            System.out.println(taskName +"завершен в потоке " +threadName +" Сумма = " + sum);
            return sum;
        }finally {
            activeCounter.decrementAndGet();
        }
    }
}
