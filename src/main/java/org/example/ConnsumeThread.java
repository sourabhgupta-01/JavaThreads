package org.example;

public class ConnsumeThread extends Thread {
    Company c;
    ConnsumeThread(Company c){
        this.c = c;
    }
    public void run(){
        while(true) {
            try {
                this.c.consume_items();
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            try {
                Thread.sleep(1000);
            } catch (Exception e) {

            }
        }
    }
}
