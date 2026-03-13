package org.example;

import java.io.IOException;

public class Zad1 {

    public static void main(String[]args){
        //which program test path
        ProcessBuilder processBuilder = new ProcessBuilder("/usr/bin/firefox", "/home/wojtek/Downloads/Zadania.pdf");
        try {
            processBuilder.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
