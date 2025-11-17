package com.threading.synchronization.locks;

import com.sun.source.tree.NewArrayTree;

import java.sql.Time;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAcccount {
    int balance=100;
    private final Lock lock=new ReentrantLock();
    public void withDraw(int amount) {
        System.out.println(Thread.currentThread().getName() + " is attempting to withdraw..........");
        try{
            if(lock.tryLock(1000,TimeUnit.MILLISECONDS)){
                if(balance>=amount){
                    Thread.sleep(3000);
                    System.out.println(Thread.currentThread().getName()+" has a lock and is withdrawing");
                    this.balance-=amount;
                    System.out.println("Amount withdrawn "+amount+". Remaining balance "+this.balance);
                }else{
                    System.out.println("Insufficient Balance ");
                }
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
