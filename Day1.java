//Q01
import java.util.*;
public class Day1_Q01{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println();
        System.out.println("Annual Salary ");
        double income = sc.nextDouble();
        double baseTax = 0;
        if(income > 300000)baseTax=0;
        if (income > 300000) {
            baseTax += (Math.min(income, 700000) - 300000) * 0.05;
        }
        if (income > 700000) {
            baseTax += (Math.min(income, 1200000) - 700000) * 0.1;
        }
        if (income > 1200000) {
            baseTax += (income - 1200000) * 0.15;
        }
        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netIncome = income - totalTax;
        System.out.printf("Base Tax       : Rs %.2f%n", baseTax);
        System.out.printf("Cess (4%%)      : Rs %.2f%n", cess);
        System.out.printf("Total Tax      : Rs %.2f%n", totalTax);
        System.out.printf("Net Take-Home  : Rs %.2f%n", netIncome);
    }
}
//Q02

import java.util.Scanner;

public class Day01_Q02 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter destination zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter shipment weight: ");
        double weight = sc.nextDouble();

        System.out.print("Is the cargo hazardous? (true/false): ");
        boolean hazardous = sc.nextBoolean();

        System.out.print("Is priority overnight service selected? (true/false): ");
        boolean priority = sc.nextBoolean();

        double rate = 0;

        // Set rate according to destination zone
        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid destination zone!");
                return;
        }
        double baseCharge = weight * rate;

        double heavyFee = 0;
        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }
        double hazardFee = 0;
        if (hazardous) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.printf("\nZone Base Charge  : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
    }
}
//Q3

import java.util.Scanner;

public class Day01_Q03 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        int daysInMonth = 0;
        if (month == 1 || month == 3 || month == 5 ||
            month == 7 || month == 8 || month == 10 ||
            month == 12) {
            daysInMonth = 31;
        }
        else if (month == 4 || month == 6 ||
                 month == 9 || month == 11) {
            daysInMonth = 30;
        }
        else if (month == 2) {

            if ((year % 400 == 0) ||
                (year % 4 == 0 && year % 100 != 0)) {
                daysInMonth = 29;
            } else {
                daysInMonth = 28;
            }
        }
        else {
            System.out.println("Invalid month!");
            sc.close();
            return;
        }

        if (day < 1 || day > daysInMonth) {
            System.out.println("Invalid date!");
        }
        else {
            day++;

            if (day > daysInMonth) {
                day = 1;
                month++;

                if (month > 12) {
                    month = 1;
                    year++;
                }
            }

            System.out.printf("Next Date: %02d-%02d-%04d%n",
                              day, month, year);
        }

    }
}
//Q04

import java.util.Scanner;

public class Day01_Q04 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour (0-23): ");
        int hour = sc.nextInt();

        System.out.print("Enter minute (0-59): ");
        int minute = sc.nextInt();
        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            System.out.println("Invalid time!");
            sc.close();
            return;
        }
        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;
        double angle = Math.abs(hourAngle - minuteAngle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n",
                          hour, minute, angle);

        sc.close();
    }
}

