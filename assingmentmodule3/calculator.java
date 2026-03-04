package assingmentmodule3;

public class calculator {


        int add(int a, int b) {
            return a + b;
        }

        int subtract(int a, int b) {
            return a - b;
        }

        public static void main(String[] args) {
            calculator c = new calculator();
            System.out.println(c.add(10, 5));
            System.out.println(c.subtract(10, 5));
        }
    }

