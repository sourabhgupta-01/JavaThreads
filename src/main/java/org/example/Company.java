package org.example;

public class Company {
    int n;
    boolean f = false;
    synchronized public void produce_item(int n) throws Exception{
        if(f){
            wait();
        }
        this.n = n;
        System.out.println("Current Thread  producing " + this.n);
        f=true;
        notify();
    }
    synchronized public int consume_items() throws Exception{
        if(!f){
            wait();
        }
        System.out.println("Current Thread  consuming " + this.n);
        f=true;
        notify();
        return this.n;
    }
}
