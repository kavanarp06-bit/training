package day2;

import java.util.Scanner;

public class vibgyor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);
        String color;
        switch (ch) {
            case 'v':
                color = "violet";
                break;
            case 'i':
                color = "indigo";
                break;
            case 'b':
                color = "blue";
                break;
            case 'g':
                color = "green";
                break;
            case 'y':
                color = "yellow";
                break;
            case 'o':
                color = "orange";
                break;
            case 'r':
                color = "red";
                break;
            default:
              color="invalid";
        }
        System.out.println(color);
    }
}