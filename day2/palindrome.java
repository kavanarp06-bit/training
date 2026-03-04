package day2;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int original=n;
        int rev=0;
        while(n>0)
        {
            int a=n%10;
            rev=rev*10+a;
            n/=10;
            if(rev==original)
            {
                System.out.println("palindrome");
            }
            else
            {
                System.out.println(" not palindrome");
            }
        }
    }
}