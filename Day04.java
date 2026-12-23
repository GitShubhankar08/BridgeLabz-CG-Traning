//Q14 Train Arrival 24-Hour Time Addition With Day Wrap
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int hour = 22;
        int minute = 45;
        int duration = 195;

        int totalMinutes = (hour * 60) + minute + duration;

        int daysAhead = totalMinutes / 1440;

        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;

        int arrivalMinute = remainingMinutes % 60;

        System.out.println("Days Ahead: " + daysAhead);
        System.out.println("Arrival Time: " + arrivalHour + ":" + arrivalMinute);
    }
}
//Q15 Parcel Delivery Priority Lane Score Assigner

import java.util.*;
public class Day05 {
    public static void main(String[] args) {

        boolean fragile = true;
        boolean perishable = false;
        boolean express = true;
        int distance = 250;

        int score = 0;

        if (fragile) {
            score += 40;
        }

        if (perishable) {
            score += 50;
        }

        if (express) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        String tier="";

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " Tier: " + tier);
    }
}

