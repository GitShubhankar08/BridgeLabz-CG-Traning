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

        sc.close();
    }
}
