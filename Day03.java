//Q09 Smart Thermostat Seasonal Energy Mode Selector
import java.util.*;
public class Day03 {
    public static void man(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Season :");
        char season=sc.next();
        System.out.println("temprature Outside:");
        int temp=sc.nextInt();
        if(season=='S'){
            if(temp>28){
                System.out.println("High Cool");
            }
            else if (temp >= 23) {
                System.out.println("Eco Cool");
            } else {
                System.out.println("Fan Cool");
            }
        }
        else if(season=='W'){
             if (temp < 16) {
                System.out.println("High Heat");
            } else if (temp <= 22) {
                System.out.println("Eco Heat");
            } else {
                System.out.println("Fan Only");
            }
        }
        
    }
}
//Q10 University Ending Score & Honors Standing Converter
import java.util.Scanner;

public class Day03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();

        String view = (code & 1) != 0 ? "Yes" : "No";
        String edit = (code & 2) != 0 ? "Yes" : "No";
        String delete = (code & 4) != 0 ? "Yes" : "No";

        System.out.println("Code " + code + " -> View: " + view +
                " | Edit: " + edit + " | Delete: " + delete);

        sc.close();
    }
}
//Q11 Water Supply Meter Tiered Commercial Bill
import java.util.Scanner;

public class Day03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of Subject 1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter marks of Subject 2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter marks of Subject 3: ");
        int m3 = sc.nextInt();

        double percentage = (m1 + m2 + m3) / 3.0;
        double score = percentage / 10;

        String result;

        if (m1 < 40 || m2 < 40 || m3 < 40) {
            result = "Fail";
        } else if (score >= 8.5 && m1 >= 50 && m2 >= 50 && m3 >= 50) {
            result = "First Division with Distinction";
        } else if (score >= 6.0) {
            result = "First Division";
        } else if (score >= 4.0) {
            result = "Pass";
        } else {
            result = "Fail";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                percentage, score, result);

    }
}
//Q12 Water Supply Meter Tiered Commercial Bill

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double usage = 65;
        double charge = 0;
        double rebate = 0;
        double levy = 0;
        double total;

        if (usage <= 20) {
            charge = usage * 15;
        } 
        else if (usage <= 50) {
            charge = (20 * 15) + ((usage - 20) * 28);
        } 
        else {
            charge = (20 * 15) + (30 * 28) + ((usage - 50) * 42);
        }

        if (usage < 15) {
            rebate = 100;
        }

        if (usage > 60) {
            levy = charge * 0.12;
        }

        total = charge + levy - rebate;

        System.out.println("Usage Charge: Rs " + charge);
        System.out.println("Levy (12%): Rs " + levy);
        System.out.println("Total: Rs " + total);
    }
}
//Q13 Exact Change Coin & Note Minimum Breakdown

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int paid = 2000;
        int fare = 637;

        int change = paid - fare;

        System.out.println("Change Owed: Rs " + change);

        int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int i = 0; i < notes.length; i++) {

            int count = change / notes[i];

            if (count > 0) {
                System.out.print(notes[i] + "x" + count + " | ");
            }

            change = change % notes[i];
        }
    }
}
