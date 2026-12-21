//Q05
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Credit Score: ");
        int score = sc.nextInt();

        System.out.print("Enter Annual Income: ");
        double income = sc.nextDouble();

        System.out.print("Enter Debt Ratio: ");
        double debt = sc.nextDouble();

        String decision;

        if (score < 600) {
            decision = "Rejected";
        } else if (score >= 750 && debt <= 40) {
            decision = "Approved (Prime 9.0%)";
        } else if (score >= 600 && score <= 749 && debt <= 35 && income >= 400000) {
            decision = "Approved (Standard 11.5%)";
        } else {
            decision = "Manual Review";
        }

        System.out.println("Loan Decision: " + decision);

    }
}
//Q06
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Not a Quadratic Equation");
        } else {
            double discriminant = b * b - 4 * a * c;

            System.out.printf("Discriminant: %.2f", discriminant);

            if (discriminant > 0) {
                double firstRoot = (-b + Math.sqrt(discriminant)) / (2 * a);
                double secondRoot = (-b - Math.sqrt(discriminant)) / (2 * a);

                System.out.println(" | Nature: Two Real Roots");
                System.out.printf("Root 1: %.2f | Root 2: %.2f%n", firstRoot, secondRoot);

            } else if (discriminant == 0) {
                double root = -b / (2 * a);

                System.out.println(" | Nature: One Repeated Real Root");
                System.out.printf("Root: %.2f%n", root);

            } else {
                System.out.println(" | Nature: Complex (No Real Roots)");
            }
        }
    }
}
//Q07
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Room Type (S/D/U): ");
        char room = sc.next().charAt(0);

        System.out.print("Enter Number of Nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak Season (Yes/No): ");
        String peak = sc.next();

        System.out.print("Weekend (Yes/No): ");
        String weekend = sc.next();

        System.out.print("Breakfast (Yes/No): ");
        String breakfast = sc.next();

        double rate = 0;

        if (room == 'S' || room == 's') {
            rate = 2500;
        } else if (room == 'D' || room == 'd') {
            rate = 4000;
        } else if (room == 'U' || room == 'u') {
            rate = 7000;
        } else {
            System.out.println("Invalid Room Type");
            return;
        }

        if (peak.equalsIgnoreCase("Yes")) {
            rate = rate + (rate * 0.25);
        }

        if (weekend.equalsIgnoreCase("Yes")) {
            rate = rate + 500;
        }

        if (breakfast.equalsIgnoreCase("Yes")) {
            rate = rate + 350;
        }

        double total = rate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", rate);
        System.out.printf("3-Night Total: Rs %.2f%n", total);
    }
}
//Q08
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Zone 1 coordinates:");
        System.out.print("Enter x1: ");
        int x1 = sc.nextInt();
        System.out.print("Enter y1: ");
        int y1 = sc.nextInt();
        System.out.print("Enter x2: ");
        int x2 = sc.nextInt();
        System.out.print("Enter y2: ");
        int y2 = sc.nextInt();

        System.out.println("Enter Zone 2 coordinates:");
        System.out.print("Enter x3: ");
        int x3 = sc.nextInt();
        System.out.print("Enter y3: ");
        int y3 = sc.nextInt();
        System.out.print("Enter x4: ");
        int x4 = sc.nextInt();
        System.out.print("Enter y4: ");
        int y4 = sc.nextInt();

        int width = Math.min(x2, x4) - Math.max(x1, x3);
        int height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {
            int area = width * height;
            System.out.println("Zones Overlap: Yes | Overlap Area: " + area + " sq.m");
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }
    }
}
