package com.threading.threadpools.barrierExample;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;

public class CyclicBarierExample {
    public static void main(String[] args) {
        int numberOfService=3;
        CyclicBarrier barrier=new CyclicBarrier(numberOfService,()->{
            System.out.println("The processes has been completed");
        });
        Thread dbThread=new Thread(new Subsystem(1000,"Database",barrier));
        Thread opsThread=new Thread(new Subsystem(2000,"Devops",barrier));
        Thread serverThread=new Thread(new Subsystem(2000,"Web Server",barrier));
        dbThread.start();
        opsThread.start();
        serverThread.start();
        barrier.reset();
    }
}

class Subsystem implements Runnable{
    private final int initializationTime;
    private final String systemName;
    private final CyclicBarrier barrier;
    public Subsystem(int initializationTime,String systemName,CyclicBarrier barrier){
        this.initializationTime=initializationTime;
        this.systemName=systemName;
        this.barrier=barrier;
    }

    @Override
    public void run() {
        try{
           System.out.println("The "+this.systemName+" is starting.....");
           System.out.println("The process is happening");
           Thread.sleep(this.initializationTime);
           barrier.await();
        } catch (InterruptedException | BrokenBarrierException e) {
            Thread.currentThread().interrupt();
        }
    }
}
