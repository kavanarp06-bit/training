package assingmentmodule3;

public class numbercheck {
    static void checkNumber(int n) {
            if (n > 0)
                System.out.println("Positive");
            else if (n < 0)
                System.out.println("Negative");
            else
                System.out.println("Zero");
        }

        public static void main(String[] args) {
            checkNumber(3);
        }
    }

