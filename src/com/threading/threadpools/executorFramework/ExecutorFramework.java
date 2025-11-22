package com.threading.threadpools.executorFramework;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorFramework {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        ExecutorService executorService= Executors.newFixedThreadPool(9); // creates a thread pool of 9 threads for us which runs the factorial method.
        long startTime=System.currentTimeMillis();
        for(int i=0 ; i<9 ; i++){
            int finalI=i;
         Future<String> finalValue=  executorService.submit(()->{
                long fact= 0;
                try {
                    fact = NormalThreadExample.factorial(finalI);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Factorial of "+finalI+" =="+" "+fact);
                return "Operation "+finalI+" Done";
            });
        }
        executorService.shutdown(); // all the threads created are getting shutdown and the threads cannot be used again.
        System.out.println("Total time taken "+(System.currentTimeMillis()-startTime));


        // DIFFERENCE BETWEEN RUNNABLE AND CALLABLE


    }
}
