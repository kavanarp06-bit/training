package day1;
import java.util.Scanner;
public class divby5and3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int a = sc.nextInt();
        if (a % 3 == 0 && a % 5 == 0) {
            System.out.print("divisible");
        } else {
            System.out.print("not divisible");
        }
    }
}