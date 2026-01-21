package com.theo.hailValhalla.utils;

public class Battle  {

    private Battle(){
        throw new IllegalStateException("Utility class");
    }

    public static void checkBattles(int battle) {
        String rank;
        if (battle < 1000) {
            rank = "Cubborn";
        } else if (battle >= 1000 && battle <= 2000) {
            rank = "Bronze";
        } else if (battle > 2000 && battle <= 5000) {
            rank = "Silver";
        } else if (battle > 5000 && battle <= 8000) {
            rank = "Gold";
        } else if (battle > 8000 && battle <= 10000) {
            rank = "Platinum";
        } else {
            rank = "Radiant";
        }

        System.out.println("With " + battle + " , you are " + rank + "!");
    }
}
