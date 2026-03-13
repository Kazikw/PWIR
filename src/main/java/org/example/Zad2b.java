package org.example;

public class Zad2b implements Runnable{
    int number;

    public Zad2b(int number) {
        this.number = number;
    }

    @Override
    public void run() {
        System.out.println("hello world from thread!" + this.number);
    }
    public  static void main(String[] args) {
//        Zad2b zad2 = new Zad2b();
        Thread[] arr = new Thread[5];
        for (int i = 0; i <5; i++){
            arr[i] = new Thread(new Zad2b(i));
        }
        for (int i = 0 ; i < 5 ; i++){
            arr[i].start();
        }
//        thread.start();
    }
}
