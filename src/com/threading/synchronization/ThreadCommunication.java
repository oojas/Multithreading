package com.threading.synchronization;

public class ThreadCommunication {
    public static void main(String[] args) {
        SharedResource resource=new SharedResource();
        Thread t1=new Thread(new Producer(resource));
        Thread t2=new Thread(new Consumer(resource));
        t1.start();
        t2.start();
    }
}

class SharedResource{
    int data;
    boolean hasData;


    public synchronized void produce(int data){
        while(this.hasData){
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        this.data=data;
        hasData=true;
        System.out.println("Produced: "+this.data);
        notify();
    }

    public synchronized void consume(){
        while(!hasData){
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        hasData=false;
        System.out.println("Consumed: "+this.data);
         notify();
    }
}

class Producer implements Runnable{
    SharedResource resource;
    public Producer(SharedResource resource){
        this.resource=resource;
    }

    @Override
    public void run() {
        for(int i=0 ; i<10 ; i++){
            resource.produce(i);
        }
    }
}

class Consumer implements Runnable{
    SharedResource resource;
    public Consumer(SharedResource resource){
        this.resource=resource;
    }

    @Override
    public void run() {
        for(int i=0 ; i<10 ; i++){
            resource.consume();
        }
    }
}