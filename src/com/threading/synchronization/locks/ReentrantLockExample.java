package com.threading.synchronization.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReentrantLockExample {
    private final Lock lock=new ReentrantLock(true);
    // in ReentrantLock we are giving true to fairness. This means that every thread will be fairly given the resource. No
    // thread will be starved

    public void outerMethod(){
        try{
            lock.lock();
            System.out.println(Thread.currentThread().getName()+" is locked on this method");
            innerMethod();
            System.out.println("Outer Method");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
        }
    }

    public void innerMethod(){
        try{
            System.out.println(Thread.currentThread().getName()+" is locked on this method");
            lock.lock();
            System.out.println("Inner method");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            lock.unlock();
        }
    }

    public static void main(String[] args){
        ReentrantLockExample lockExample = new ReentrantLockExample();
        Runnable task=new Runnable() {
            @Override
            public void run() {
                lockExample.outerMethod();
            }
        };
        Thread t1=new Thread(task,"Thread 1");
        Thread t2=new Thread(task,"Thread 2");
        Thread t3=new Thread(task,"Thread 3");
        t1.start();
        t2.start();
        t3.start();
    }
}
