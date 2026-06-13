package org.example;

public class ThreadOP {
    public static void main(String[] args) {
        System.out.println("Program is started");
        int x = 45+66;
        System.out.println("x = " + x);

        // get thread name
        Thread t = Thread.currentThread(); // thread object

        String tname = t.getName(); // getName (mtehod use in thread object)
        System.out.println("Current Thread  running is name "+ tname);

        try{
            Thread.sleep(5000);
        }catch (Exception e){

        }

        t.setName("sourabh"); // set name
        System.out.println("Current Thread  running is name "+ t.getName());


        System.out.println("Current Thread  running is id "+ t.getId());
        System.out.println("Program is ended");
    }
}
