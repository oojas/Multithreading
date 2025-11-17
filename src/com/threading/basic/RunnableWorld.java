package com.threading.basic;

public class RunnableWorld implements Runnable{
    @Override
    public void run(){
        for(int i=0 ; i<10000 ; i++){
            System.out.println("RUNNABLE WORLD");
        }
    }

}
