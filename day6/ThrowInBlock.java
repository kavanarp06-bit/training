package day6;

public class ThrowInBlock {
    public static void main(String[] args) {
        try{
            System.out.println("inside try block");
            throw new ArithmeticException("Exception from catch");
        }
        finally{
            System.out.println("inside finally block");
            throw new IllegalStateException("Exception from finally");
        }

    }
}
