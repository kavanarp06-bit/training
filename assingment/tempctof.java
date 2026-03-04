package assingment;

import java.util.Scanner;

public class tempctof {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the temperature in celsious:");
        double celsious = scanner.nextDouble();
        double fahrenheit = (celsious*9/5.0)+32;
        System.out.println(celsious+ "C is equal to " + fahrenheit +"F");
    }
}
