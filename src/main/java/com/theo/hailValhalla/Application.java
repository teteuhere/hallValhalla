package com.theo.hailValhalla;

import java.util.Scanner;

import com.theo.hailValhalla.utils.Battle;

public class Application {
    public static void main(String[] args) {
        System.out.println("System Online\n");
        Scanner scan = new Scanner(System.in);

        System.out.println("What is your name warrior?");
        String name = scan.nextLine();

        System.out.println("Tell me warrior, the ammount of battles you had?");
        int battles = scan.nextInt();

        System.out.println("Hail the warrior" + name + "!");
        Battle.checkBattles(battles);
        scan.close();
    }
}
