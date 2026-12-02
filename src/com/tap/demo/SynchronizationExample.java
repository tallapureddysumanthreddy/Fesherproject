package com.tap.demo;

class Bathroom {
    synchronized void useBathroom() {
        String name = Thread.currentThread().getName(); // Get the thread name here
        try {
            System.out.println(name + " is entered into the bathroom");
            Thread.sleep(3000);
            System.out.println(name + " is using the bathroom");
            Thread.sleep(3000);
            System.out.println(name + " is left from bathroom");
            Thread.sleep(3000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class Boy extends Thread {
    Bathroom a;
    public Boy(Bathroom b) {
        a = b;
    }
    @Override
    public void run() {
        a.useBathroom();
    }
}

class Girl extends Thread {
    Bathroom a;
    public Girl(Bathroom b) {
        a = b;
    }
    @Override
    public void run() {
        a.useBathroom();
    }
}

class Others extends Thread {
    Bathroom a;
    public Others(Bathroom b) {
        a = b;
    }
    @Override
    public void run() {
        a.useBathroom();
    }
}

public class SynchronizationExample {
    public static void main(String[] args) {
        Bathroom b = new Bathroom();

        Boy bo = new Boy(b);
        bo.setName("boy");

        Girl gi = new Girl(b);
        gi.setName("girl");

        Others o = new Others(b);
        o.setName("others");

        bo.start();
        gi.start();
        o.start();
    }
}
