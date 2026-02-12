
package com.threadproject.threadproject;

class MyRunnable implements Runnable {

    @Override
    public void run() {
        System.out.println("Thread Name: " + Thread.currentThread().getName());
        System.out.println("Hello from Runnable thread");
    }
}

public class RunnableExample {

    public static void main(String[] args) {
        Thread thread = new Thread(new MyRunnable());
        thread.start();
    }
}
