package day2;

import java.util.Scanner;

public class armstrongnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;int original=n;
        while (n > 0) {
            int a = n % 10;
            sum = sum + a*a*a;
            n /= 10;
        }
        if (original==sum) {
            System.out.println("armstrrong");
        }
        else{
            System.out.println("not armstrrong");
        }
    }
}