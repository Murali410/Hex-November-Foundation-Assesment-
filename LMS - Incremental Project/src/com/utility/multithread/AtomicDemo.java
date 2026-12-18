package com.utility.multithread;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicDemo {
//    static long count=0;
//    public synchronized static void increment(){
//        count++;
//    }
    AtomicInteger count = new AtomicInteger(0);
    void main() throws InterruptedException {
        Runnable task=()->{
            for(int i=1;i<=1000;i++){
                //increment();
                count.incrementAndGet();
            }
        };
        Thread t1=new Thread(task);
        Thread t2=new Thread(task);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        IO.println(count);
        IO.println("Expected count :"+2000);
    }

}
