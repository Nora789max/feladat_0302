/*
* File: Main.java
* Author: Firle Nóra
* Copyright: 2026, Firle Nóra
* Group: Szoft II-E
* Date: 2026-12-05
* Github: https://github.com/Nora789max
* Licenc: MIT
*/

package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Firle Nóra, II-E, 2026-12-05");
        System.out.println("Négyzet alapú gúla térfogata");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Oldal: ");
        String sideStr = scanner.nextLine();
        double side = Double.parseDouble(sideStr);

        System.out.print("Magasság: ");
        String heightStr = scanner.nextLine();
        double height = Double.parseDouble(heightStr);

        double volume = 1.0/3.0 * Math.pow(side, 2) * height;

        System.out.println("Térfogat: " + volume);
        scanner.close();
    
    }
}