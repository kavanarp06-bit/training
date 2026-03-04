package day6;
import java.util.Scanner;
public class StringBuilderDemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String input=sc.nextLine();
        StringBuilder sb=new StringBuilder(input);
        sb.append("alien force");
        System.out.println(sb);
        //insert
        sb.insert(1,"XLR8");
        System.out.println(sb);
        //delete
        sb.delete(1,5);
        System.out.println(sb);
        //replace
        sb.replace(6,11,"Ultimate Alien");
        System.out.println(sb);
        //reverse
        sb.reverse();
        System.out.println(sb);
    }
}
