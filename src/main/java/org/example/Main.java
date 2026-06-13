package org.example;

import java.util.function.Consumer;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Company c = new Company();
        ProducerThread p = new ProducerThread(c);
        ConnsumeThread cs = new ConnsumeThread(c);
        p.start();
        cs.start();
    }
}