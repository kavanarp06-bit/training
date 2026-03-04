package day3;

import java.util.Scanner;

public class FIBANACCI {
    void fib(int n)
    {
        int a=0,b=1,c;
        System.out.print("fibanacci series");
        for(int i=0;i<=n;i++){
            System.out.print(a+" ");
            c=a+b;
            a=b;
            b=c;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter one number");
        int n = sc.nextInt();
        FIBANACCI ob=new FIBANACCI();
        ob.fib(n);
    }
}