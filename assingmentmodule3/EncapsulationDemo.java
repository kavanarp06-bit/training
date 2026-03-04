package assingmentmodule3;

public class EncapsulationDemo {


        private int value;

        public void setValue(int v) {
            value = v;
        }

        public int getValue() {
            return value;
        }

        public static void main(String[] args) {
            EncapsulationDemo e = new EncapsulationDemo();
            e.setValue(50);
            System.out.println(e.getValue());
        }
    }

