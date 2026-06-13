package org.example;

// creating our thread using Runnable Interface
public class MyThreads implements Runnable {
    @Override
    public void run() {
        // task for thread

        for(int i=0;i<10; i++){
            System.out.println("Value of i is "+i);
            try{
                Thread.sleep(1000);
            }catch(Exception e){

            }
        }
    }



    public static void main(String[] args) {
        MyThreads t1 = new MyThreads();
        Thread thr = new Thread(t1);
        thr.start();

        MyAnotherThread a1 = new MyAnotherThread();
        a1.start();
    }


}

// Runnable is a interface
// Runnable have to start method
// Runnable is good approach because you can extend the thread classs aster implements the  runable class


// Thread is a class
// Thread have start methods

// Life cycle of thread

//  Thread Operations
// Threads class provides methods to perform, operations wih threads.
// this thread class is present in java.lang package. so we dont need to import package;
// Some important thread methods
// public string getName() -> return the name of threads
// public void setName(String name) -> set the name of thread.
// public void run() -> contains the task of threads
// public void start() -> start thread by allocating resources
// public long getId() - > returns the id of thread
// setPriority(p), getPriority() -> set and get the priority
// slee().join(), interrupt(), resume(),, stop()....etc



// Demon Thread
// Demon Thread in java is a service provider Thread that provides servisec to user thread.
// setDemon(Boolean)
// public  Boolean isDeamon()
// Garbage Collector is a best example of Demon thread

// Producer Consumer problem......
// Synchronized, Inter-thread communications