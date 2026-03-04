package day2;

import java.util.Scanner;

public class yieldswitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch=sc.next().charAt(0);
        switch(ch)
        {
            case 'V':System.out.println("VIOLET");break;
            case 'I':System.out.println("INDIGO");break;
            case 'B':System.out.println("BLUE");break;
            case 'G':System.out.println("GREEN");break;
            case 'Y':System.out.println("YELLOW");break;
            case 'O':System.out.println("ORANGE");break;
            case 'R':System.out.println("RED");break;
            default:
                System.out.println("Invalid");
        }
    }
}