package com.threading.basic;

public class ThreadTypes extends Thread{
    public ThreadTypes(String name){
        super(name);
    }
    @Override
    public void run(){
        System.out.println("HELLO WORLD!!!!!!!!!!");
    }
    public static void main(String[] args){
        ThreadTypes t1=new ThreadTypes("t1");
        ThreadTypes t2=new ThreadTypes("t2");
        t1.setDaemon(true);
        t1.start();
        t2.start();
        System.out.println("END MAIN");
    }
}

/* TYPES OF METHODS IN THREAD
* start
* run
* setPriority
* yield : Basically hints JVM that this thread's work can be paused and the resource can be given to another thread.
* setDaemon : These are the types of threads that work in the background like garbage collection, the JVM does not wait for these threads to complete.
* Once the main method is complete, these threads get terminated even if their operations have not been completely yet.
* */
