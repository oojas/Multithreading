package com.threading.synchronization.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteCounter {
    private ReadWriteLock lock=new ReentrantReadWriteLock(true);
    private final Lock readLock= lock.readLock();
    private final Lock writeLock=lock.writeLock();
    int count=0;
    public int getCount(){
        try{
            readLock.lock();
            return this.count;
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }finally {
            readLock.unlock();
        }
    }
    public void increment(){
        try{
            writeLock.lock();
            this.count++;
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }finally {
            writeLock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReadWriteCounter counter=new ReadWriteCounter();
        Runnable readTask=new Runnable() {
            @Override
            public void run() {
                for(int i=0 ; i<10 ; i++){
                    System.out.println(Thread.currentThread().getName()+" is reading the counter value and the counter value is "+counter.getCount());
                }
            }
        };
        Runnable writeTask=new Runnable(){
            @Override
            public void run(){
            for(int i=0 ; i<10 ; i++){
                System.out.println(Thread.currentThread().getName()+" is writing on the counter ");
                counter.increment();
            }
            }
        };
        Thread rthread1=new Thread(readTask,"Read Thread 1");
        Thread rthread2=new Thread(readTask,"Read Thread 2");
        Thread wthread1=new Thread(writeTask,"Write Thread 1");
        rthread1.start();
        rthread2.start();
        wthread1.start();

        rthread1.join();
        rthread2.join();
        wthread1.join();

        System.out.println("Final Counter value "+counter.getCount());
    }
}
