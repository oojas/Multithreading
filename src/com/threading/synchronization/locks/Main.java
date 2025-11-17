package com.threading.synchronization.locks;

import com.sun.source.util.TaskListener;

public class Main {
    public static void main(String[] args){
        BankAcccount sbi=new BankAcccount();
        Runnable task=new Runnable() {
            @Override
            public void run() {
                    sbi.withDraw(50);
            }
        };
        Thread t1=new Thread(task,"Thread 1");
        Thread t2=new Thread(task,"Thread 2");
        t1.start();
        t2.start();
    }
}
