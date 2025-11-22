package com.threading.synchronization.lambdaExpression;

public class SharedResource {
    int data;
    boolean hasData;
    public synchronized void produce(int data) throws InterruptedException {
        while(this.hasData){
            wait();
        }
        this.data=data;
        hasData=true;
        System.out.println("Produced Data: "+this.data);
        notify();
    }
    public synchronized void consume() throws InterruptedException {
        while(!this.hasData){
            wait();
        }
        this.hasData=false;
        System.out.println("Consumed Data: "+this.data);
        notify();
    }

    public static void main(String[] args) {
        SharedResource resource=new SharedResource();
       Runnable consumer= consumerRunnable(resource);
       Runnable producer=producerTask(resource);
       Thread t1=new Thread(producer);
       Thread t2=new Thread(consumer);
       t1.start();
       t2.start();

    }

    private static Runnable producerTask(SharedResource resource) {
        return ()->{
            for(int i=0 ; i<10 ; i++){
                try{
                    resource.produce(i);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };
    }

    private static Runnable consumerRunnable(SharedResource resource) {
        return ()->{
          for(int i=0 ; i<10 ; i++){
              try {
                  resource.consume();
              } catch (InterruptedException e) {
                  Thread.currentThread().interrupt();
              }
          }
        };
    }
}
