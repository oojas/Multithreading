package com.threading.threadpools.executorFramework;
import java.util.concurrent.*;

public class CountdownLatchExecution {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        // CountDownLatch is not reusable. ONce the countdown is completed, it cannot be used again.
        int numberOfServices=3;
        ExecutorService service= Executors.newFixedThreadPool(6);
        CountDownLatch latch=new CountDownLatch(numberOfServices);
        service.submit(new Dependent(latch));
        service.submit(new Dependent(latch));
        service.submit(new Dependent(latch));
        latch.await();
        service.shutdown();
    }
}

record Dependent(CountDownLatch latch) implements Callable<String> {
    @Override
    public String call() throws Exception {
        try {
            System.out.println("Starting the dependent service");
            Thread.sleep(1000);
        } catch (RuntimeException e) {
            Thread.currentThread().interrupt();
        } finally {
            latch.countDown();
        }
        return "Service started";
    }
}
