package com.threading.threadpools.executorFramework;

public class NormalThreadExample {
    public static void main(String[] args) throws InterruptedException {
        long startTime=System.currentTimeMillis();
        Thread[] thread=new Thread[9];
        for(int i=1 ; i<10 ; i++){
            int finalI = i;
            thread[i-1]=new Thread(
                    ()->{
                        long fact= 0;
                        try {
                            fact = factorial(finalI);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        System.out.println("Factorial of "+ finalI +"=="+fact);
            }
            );
            thread[i-1].start();
        }
        for(Thread t:thread){
            t.join();
        }
        System.out.println("Time spent calculating factorial "+ (System.currentTimeMillis()-startTime));
    }
    public static long factorial(int i) throws InterruptedException {
        Thread.sleep(1000);
        long fact=1;
        for(int k=1 ; k<=i ; k++){
            fact=fact*k;
        }
        return fact;
    }
}
