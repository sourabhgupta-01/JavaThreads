package org.example;

public class MyAnotherThread extends Thread {
    public void run() {
        // task for thread
        for(int i=10; i>=0; i++){
            System.out.println(i);
            try{
                Thread.sleep(1000);
            }catch(Exception e){

            }
        }
    }
}
