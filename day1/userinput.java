package day1;
import java.util.Scanner;
public class userinput {
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
       /*System.out.println("enter a number");
        int a=sc.nextInt();
        System.out.println(a);
        System.out.println("enter a paragraph");
        String b=sc.nextLine();
        System.out.println(b);*/

        System.out.println("enter a character");
    char ch=sc.next().charAt(0);
    System.out.println(ch);
    }
}
