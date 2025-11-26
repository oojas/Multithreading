package com.threading.threadpools.executorFramework;

import java.util.concurrent.Callable;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CyclicBarierExe {
    public static void main(String[] args) {
        int numberOfServices=3;
        ExecutorService service= Executors.newFixedThreadPool(4);
        CyclicBarrier barrier=new CyclicBarrier(numberOfServices);
        service.submit(new DependentService(barrier));
        service.submit(new DependentService(barrier));
        service.submit(new DependentService(barrier));
        service.shutdown();
    }
}

class DependentService implements Callable<String>{
    private final CyclicBarrier barrier;
    public DependentService(CyclicBarrier barrier){
        this.barrier=barrier;
    }
    @Override
    public String call() throws Exception{
        try {
            System.out.println("Starting the dependent service");
            Thread.sleep(1000);
        } catch (RuntimeException e) {
            Thread.currentThread().interrupt();
        } finally {
            barrier.await();
        }
        return "Service started";
    }

}
