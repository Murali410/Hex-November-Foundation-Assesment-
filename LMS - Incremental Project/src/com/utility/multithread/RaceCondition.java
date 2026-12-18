package com.utility.multithread;

public class RaceCondition {
    static long count=0;
    static void increment(){
        count++;
    }
    void main() throws InterruptedException {
        Runnable task = ()->{
            for(int i=1;i<1000;i++){
                increment();
            }
        };
        Thread t1=new Thread(task);
        Thread t2=new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        IO.println(count);
        IO.println("Expected count "+2000);
    }

}
