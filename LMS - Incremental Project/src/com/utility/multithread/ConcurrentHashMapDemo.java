package com.utility.multithread;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {
    static Map<Integer,String> map=new ConcurrentHashMap<>();
    void main() throws InterruptedException {
        Thread t1=new Thread(()->{
            for(int i=1;i<=100;i++){
                map.put(i,"Record "+i);
            }
        });
        Thread t2=new Thread(()->{
            for(int i=101;i<=200;i++){
                map.put(i,"Record "+i);
            }
        });
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        IO.println(map.size());
    }
}
