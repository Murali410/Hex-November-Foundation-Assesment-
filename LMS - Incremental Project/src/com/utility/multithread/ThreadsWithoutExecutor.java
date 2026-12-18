package com.utility.multithread;

public class ThreadsWithoutExecutor {
    String[] emails = {"harry@gmail.com","ron@gmail.com", "hermione@gmail.com", "neville@gmail.com", "ginni@gmail.com"};
    public void sendEmails(String email) throws InterruptedException {
        if(email.equals("ron@gmail.com")){
            Thread.sleep(80000);
        }
        IO.println(Thread.currentThread().getName()+" sent mail to "+email);
    }
    void main(){
        for(String email:emails){
            Thread t = new Thread(()-> {
                try {
                    sendEmails(email);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });

     t.start();
        }
    }
}
