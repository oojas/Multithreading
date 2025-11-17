package com.threading.basic;

public class Hello {
    public static void main(String[] args){
        // Thread class
        World world=new World();
        world.start();

        // Runnable interface
        RunnableWorld runnableWorld=new RunnableWorld();
        Thread thread=new Thread(runnableWorld);
        thread.start();

      for(int i=0 ; i<10000 ; i++){
          System.out.println("Hello ");
      }
    }
}
