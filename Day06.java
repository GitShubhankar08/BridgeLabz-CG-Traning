//Q08 Longest consecutive run
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of badges: ");
        int n = sc.nextInt();
        int[] run = new int[n];

        for (int i = 0; i < n; i++) {
            run[i] = sc.nextInt();
        }

        Arrays.sort(run);

        int currentRun = 1;
        int longestRun = 1;

        for (int i = 1; i < n; i++) {
            if (run[i] == run[i - 1]) {
                continue;
            }

            if ((long) run[i] - run[i - 1] == 1) {
                currentRun++;
            } else {
                currentRun = 1;
            }

            if (currentRun > longestRun) {
                longestRun = currentRun;
            }
        }

        System.out.println("Longest Consecutive Run Length: "
                + longestRun);
    }
}
//Q10 Number Factorization Prime Building Blocks Printer
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Enter a positive number.");
        }

        int remaining = number;

        ArrayList<Integer> factors = new ArrayList<>();

        for (int divisor = 2; divisor <= remaining / divisor; divisor++) {

            while (remaining % divisor == 0) {

                factors.add(divisor);
                remaining = remaining / divisor;
            }
        }

        if (remaining > 1) {
            factors.add(remaining);
        }

        System.out.println(factors);
    }
}
//Q11. Bank Deposit Batch Multi-Rule Filter With Early Abort
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of deposits: ");
        int n = sc.nextInt();

        int[] deposits = new int[n];

        System.out.println("Enter deposit amounts:");

        for (int i = 0; i < n; i++) {
            deposits[i] = sc.nextInt();
        }

        long totalCash = 0;

        for (int amount : deposits) {

            if (amount == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }
            if (amount == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }

            totalCash += amount;

            System.out.println("Counted deposit: Rs " + amount);
        }

        System.out.println("Audited Valid Total: Rs " + totalCash);

    }
}
