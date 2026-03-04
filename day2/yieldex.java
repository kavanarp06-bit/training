package day2;

import java.util.Scanner;

public class yieldex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        String color=switch (ch) {
            case'V'->{yield "violet";}
            case'I'->{yield "indigo";}
            case'B'->{yield "blue";}
            case'G'->{yield "green";}
            case'Y'->{yield "yellow";}
            case'O'->{yield "orange";}
            case'R'->{yield "red";}
            default->{yield "invalid input";}
        };
        System.out.print(color);
    }
}