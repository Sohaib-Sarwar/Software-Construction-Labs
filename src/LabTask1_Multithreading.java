/**
 * Lab Task 1: Introduction to Multithreading
 * Objective: To create and execute multiple threads in Java.
 * 
 * This program creates two threads:
 * - Thread 1: Prints numbers from 1 to 10
 * - Thread 2: Prints squares of numbers from 1 to 10
 */

class NumberPrinter implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread 1: Printing numbers from 1 to 10");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i);
            try {
                Thread.sleep(100); // Sleep to demonstrate concurrency
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Thread 1: Completed");
    }
}

class SquarePrinter extends Thread {
    @Override
    public void run() {
        System.out.println("Thread 2: Printing squares from 1 to 10");
        for (int i = 1; i <= 10; i++) {
            System.out.println("Square of " + i + " = " + (i * i));
            try {
                Thread.sleep(100); // Sleep to demonstrate concurrency
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Thread 2: Completed");
    }
}

public class LabTask1_Multithreading {
    public static void main(String[] args) {
        System.out.println("=== Lab Task 1: Introduction to Multithreading ===\n");
        
        // Creating thread using Runnable interface
        Thread thread1 = new Thread(new NumberPrinter());
        
        // Creating thread by extending Thread class
        Thread thread2 = new SquarePrinter();
        
        // Starting both threads
        thread1.start();
        thread2.start();
        
        try {
            // Wait for both threads to complete
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("\nMain thread: All threads completed execution!");
    }
}
