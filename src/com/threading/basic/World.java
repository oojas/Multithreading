package com.threading.basic;

public class World extends Thread{
    @Override
    public  void run(){
        for(int i=0 ; i<10000 ; i++){
            System.out.println("World");
        }
    }
    public static void main(String[] args){

    }
}
