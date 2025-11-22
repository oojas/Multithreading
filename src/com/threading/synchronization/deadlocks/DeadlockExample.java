package com.threading.synchronization.deadlocks;

public class DeadlockExample {
    public static void main(String[] args) {
        Pen pen=new Pen();
        Paper paper=new Paper();
        Runnable task1=new Runnable() {
            @Override
            public void run() {
                pen.writingWithPenAndPaper(paper); // writingWithPenAndPaper has pen's lock but it is also trying to get paper's lock.
            }
        };
        Runnable task2=new Runnable() {
            @Override
            public void run() {
                synchronized (pen){ // using synchronized ensures that writingWithPaperAndPen can only acquire paper's lock
                    //when it also has pen's lock and this resolved deadlock
                    paper.writingWithPaperAndPen(pen);
                }
                // writingWithPaperAndPen has paper's lock and it also trying to have pen's lock.
            }
        };
        Thread t1=new Thread(task1,"Thread 1");
        Thread t2=new Thread(task2,"Thread 2");
        t1.start();
        t2.start();
    }

}
class Pen{
    public synchronized void writingWithPenAndPaper(Paper paper){
        System.out.println(Thread.currentThread().getName()+" is using pen "+this+" and trying to write");
        paper.finishWriting();
    }
    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName()+" finished using pen "+this);
    }
}

class Paper{
    public synchronized void writingWithPaperAndPen(Pen pen){
        System.out.println(Thread.currentThread().getName()+" is using paper "+this+" and trying to write");
        pen.finishWriting();
    }
    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName()+" finished using paper "+this);
    }
}
