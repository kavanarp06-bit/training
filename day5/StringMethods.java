package day5;

import java.security.KeyStore;
import java.util.Scanner;

public class StringMethods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a string");
        String str = sc.nextLine();
        System.out.println("length:" + str.length());
        System.out.println("uppercase:" + str.toUpperCase());
        System.out.println("lowercase:" + str.toLowerCase());
        System.out.println("character at index:" + str.charAt(2));
        System.out.println("substring:" + str.substring(0, 4));
        String str1 = "Alien Force";
        System.out.println("concat:" + str.concat(str1));
        System.out.println("using" + str + str1);
        System.out.println("equals:" + str.equals("ben 10"));
        System.out.println(str.equalsIgnoreCase("ben10"));
        System.out.println(str.replace("10", "ten"));
        String speed = " " + str + " ";
        System.out.println(speed.trim());
        System.out.println(str.startsWith("B"));
        System.out.println(str.endsWith("B"));
        System.out.println(str.indexOf("e"));
        String[] words = str.split(" ,");
        for (String word : words) {
            System.out.println(word);
        }
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (Character.isLetter(c))
            {
                System.out.println(c + "is a letter");
            }
        else if (Character.isDigit(c)) {
                System.out.println(c + "is a driver");

            } else {
                System.out.println(c+ "is neither a letter nor a digit");
            }
        }
    }
}