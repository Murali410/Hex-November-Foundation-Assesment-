package com.utility.multithread;

public class WithThread {
    void main() throws InterruptedException {
        long startTime = System.currentTimeMillis(); // this is done by main thread
        // Create a custom thread to upload java videos
        Thread t1=new Thread(()-> {
            try {
                uploadVideo("java");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }); // T1
        // Create a custom thread to upload python videos
        Thread t2=new Thread(()-> {
            try {
                uploadVideo("python");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }); // T2
        // start the threads
        t1.start();
        t2.start();
        // delay main until the custom threads are done
        t1.join();  // main will wait for further execution until t1 is done
        t2.join();  // main will wait for further execution until t2 is done
        IO.println(System.currentTimeMillis()-startTime); // main thread doing this
    }
    // 3 threads at play : t1 t2 main
    public void uploadVideo(String course) throws InterruptedException {
        for(int i=1;i<=3;i++){
            IO.println("Thread "+Thread.currentThread().getName()+" is uplaoding "+course+i);
            Thread.sleep(1000);
        }
    }
}
