package com.utility.multithread;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadsWithExecutor {
    String[] emails = {"harry@gmail.com","ron@gmail.com", "hermione@gmail.com", "neville@gmail.com", "ginni@gmail.com"};
    public void sendEmails(String email) throws InterruptedException {
        if(email.equals("ron@gmail.com")){
            Thread.sleep(80000);
        }
        IO.println(Thread.currentThread().getName()+" sent mail to "+email);
    }
    void main(){
        ExecutorService executor= Executors.newFixedThreadPool(2);
        for(String email:emails){
            executor.submit(()->{
                try {
                    sendEmails(email);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });




        }
        executor.shutdown();
    }
}
