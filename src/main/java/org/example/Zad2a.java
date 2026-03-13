package org.example;

public class Zad2a extends Thread{
    int number;
    Zad2a(int number){
        this.number = number;
    }
    @Override
    public void run(){
        System.out.println("Hello world from Zad2a number: " + this.number);
    }
    public static void main(String[] args){
        Zad2a[] arr = new Zad2a[5];
        for (int i = 0; i < 5; i++){
            arr[i] = new Zad2a(i+1);
        }
        for (int i = 0; i < 5; i++){
            arr[i].start();//start a nie run!
        }

    }
}
