//Q09
import java.util.*;
public class Day03 {
    public static void man(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Season :");
        char season=sc.next().charAt(0);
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
