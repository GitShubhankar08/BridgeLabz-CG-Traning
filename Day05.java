//Q01 Spiral

import java.util.*;

public class Day04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int rows = sc.nextInt();
        int cols = sc.nextInt();

        int[][] shelf = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                shelf[i][j] = sc.nextInt();
            }
        }

        int top = 0;
        int bottom = rows - 1;
        int left = 0;
        int right = cols - 1;

        System.out.print("Spiral Order: [");

        while (top <= bottom && left <= right) {

            for (int i = left; i <= right; i++)
                System.out.print(shelf[top][i] + " ");
            top++;

            for (int i = top; i <= bottom; i++)
                System.out.print(shelf[i][right] + " ");
            right--;

            if (top <= bottom) {
                for (int i = right; i >= left; i--)
                    System.out.print(shelf[bottom][i] + " ");
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--)
                    System.out.print(shelf[i][left] + " ");
                left++;
            }
        }

        System.out.println("]");
    }
}
//Q02 Rotate 90 degree clockwise

import java.util.*;

public class Day05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // Transpose
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }

        // Reverse each row
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;

            while (left < right) {
                int temp = arr[i][left];
                arr[i][left] = arr[i][right];
                arr[i][right] = temp;

                left++;
                right--;
            }
        }

        System.out.println("Rotated 90 Clockwise:");

        for (int i = 0; i < n; i++) {
            System.out.println(Arrays.toString(arr[i]));
        }
    }
}
//Q03 Saddle point

import java.util.Scanner;

public class SaddlePoint {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] arr = new int[3][3];

        System.out.println("Enter the elements of the matrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean found = false;

        for (int i = 0; i < 3; i++) {

            int min = arr[i][0];
            int col = 0;

            // Find the minimum element in the current row
            for (int j = 1; j < 3; j++) {
                if (arr[i][j] < min) {
                    min = arr[i][j];
                    col = j;
                }
            }

            // Check whether it is maximum in its column
            boolean isSaddle = true;

            for (int k = 0; k < 3; k++) {
                if (arr[k][col] > min) {
                    isSaddle = false;
                    break;
                }
            }

            if (isSaddle) {
                System.out.println("Saddle Point: " + min);
                System.out.println("Position: Row " + (i + 1) + ", Col " + (col + 1));
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}
//Q04 pascal Triangle

import java.util.Scanner;

public class PascalTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int n = sc.nextInt();

        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++) {

            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i) {
                    arr[i][j] = 1;
                } else {
                    arr[i][j] = arr[i - 1][j - 1] + arr[i - 1][j];
                }

                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }
}
// Q05 Daily prrofit max unbroken streak total
public class Main {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] profit=new int[n];
        for(int i=0;i<n;i++){
            profit[i]=sc.nextInt();
        }
     

        int currentSum = profit[0];
        int maxSum = profit[0];

        for (int i = 1; i < profit.length; i++) {

            currentSum = Math.max(profit[i], currentSum + profit[i]);

            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("Best Unbroken Streak Total: " + maxSum);
    }
}
//Q06 Grid Row-Zero Cleaner (Without Chain Reaction)
import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] grid = new int[3][3];
        boolean[] zeroRow = new boolean[3];
        boolean[] zeroCol = new boolean[3];

        System.out.println("Enter 9 elements of the grid:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] == 0) {
                    zeroRow[i] = true;
                    zeroCol[j] = true;
                }
            }
        }

        // Update the marked rows and columns
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (zeroRow[i] || zeroCol[j]) {
                    grid[i][j] = 0;
                }
            }
        }

        for (int i = 0; i < 3; i++) {
            System.out.println(Arrays.toString(grid[i]));
        }

        sc.close();
    }
}
//Q07 buy and sell stocks
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of trading days: ");
        int days = sc.nextInt();
        int[] prices = new int[days];

        System.out.println("Enter daily stock prices:");

        for (int i = 0; i < days; i++) {
            prices[i] = sc.nextInt();
        }

        int lowestPrice = prices[0];
        int bestProfit = 0;
        int buyPrice = 0;
        int sellPrice = 0;

        for (int i = 1; i < days; i++) {

            int currentPrice = prices[i];
            int profit = currentPrice - lowestPrice;

            if (profit > bestProfit) {
                bestProfit = profit;
                buyPrice = lowestPrice;
                sellPrice = currentPrice;
            }

            if (currentPrice < lowestPrice) {
                lowestPrice = currentPrice;
            }
        }

        if (bestProfit > 0) {
            System.out.println("Best Trade Profit: Rs " + bestProfit
                    + " (Buy @ Rs " + buyPrice
                    + ", Sell @ Rs " + sellPrice + ")");
        } else {
            System.out.println("Best Trade Profit: Rs 0 (No profitable trade)");
        }

    }
}
