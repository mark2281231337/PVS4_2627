package Threads;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class FileAppending {
    public static void main(String[] args) {
        System.out.println("Starting the file-gen");
        Thread writer = new Thread(()->{
            try {
                PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter("output.txt")));
                for (;;){
                    pw.println(Math.random()*1000);
                    Thread.sleep(500);

                }
            } catch (IOException | InterruptedException e) {
                System.out.println("Print thread died");
            }

        });
        writer.setDaemon(true);
        writer.start();
        Scanner sc = new Scanner(System.in);
        System.out.println("Stop file-printing with 'stop' command");
        while (!sc.nextLine().trim().equalsIgnoreCase("Stop")){
            System.out.println("Wrong command!");
        }

        System.out.println("Happy ending");
    }
}
