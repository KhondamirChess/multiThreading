package org.example;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        DataProcessor processor = new DataProcessor(5);

        for (int i = 0; i<100; i++){
            List<Integer> numbers = Arrays.asList(i, i+1,i+2);
            processor.submitTask(numbers);
        }

        Thread.sleep(1000);
        System.out.println(processor.getActiveTaskCount());

        System.out.println(processor.getTaskResult("task 1").orElse(null));

        processor.shutdown();
    }
}