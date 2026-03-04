package day2;
import java.util.Scanner;
public class whileloop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int i=2;
        while(i<=n)
        {
            System.out.print(i+" ");
            i+=2;
        }
    }
}