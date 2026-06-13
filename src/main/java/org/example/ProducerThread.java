package org.example;

public class ProducerThread extends Thread {
    Company c;
    ProducerThread(Company c) {
        this.c = c;
    }
    public void run(){
        int i= 0;
        while(true){
            try {
                this.c.produce_item(i);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
            try{
                Thread.sleep(1000);
            }catch(Exception e){

            }
        }
    }

}
