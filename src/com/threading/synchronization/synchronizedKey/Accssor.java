package com.threading.synchronization.synchronizedKey;
/*
* Since there is only one object and myThread and myThread1 are using the same resource, the value of the counter would be random
* because while executing it can happen that both the threads increment the counter from 100 to 101 concurrently, that is why
* values can be random. To fix this and ensure that only one thread can use the counter object at one time, we will write
* synchronized keyword in the increment method
* */
public class Accssor {
    public static void main(String[] args){
        Counter counter=new Counter();
        MyThread myThread=new MyThread(counter);
        MyThread myThread1=new MyThread(counter);
        myThread.start();
        myThread1.start();
        try{
            myThread.join();
            myThread1.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("COUNTER VALUE "+counter.getCount());
    }
}
