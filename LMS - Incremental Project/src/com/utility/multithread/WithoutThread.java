package com.utility.multithread;

public class WithoutThread {
    void main() throws InterruptedException{
        long startTime=System.currentTimeMillis();
        uploadVideo("java");
        uploadVideo("python");
        IO.println(System.currentTimeMillis()-startTime);
    }
    public void uploadVideo(String course) throws InterruptedException {
        for(int i=1;i<=3;i++){
            IO.println("Thread "+Thread.currentThread().getName()+" is uploading "+course+" video"+i);
            Thread.sleep(1000);
        }
    }
}
