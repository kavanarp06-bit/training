package assingmentmodule3;

public class student {

        String name;
        int marks;

        void display() {
            System.out.println(name + " " + marks);
        }

        public static void main(String[] args) {
            student s = new student();
            s.name = "Kavana";
            s.marks = 85;
            s.display();
        }
    }

