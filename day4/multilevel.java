package day4;
class Car
{
    void display(){
        System.out.println("any car company");
    }
}
class Tata extends Car{
    void display1(){
        System.out.println("tata sons");
    }
}
class Curvv extends Tata{
    void display2(){
        System.out.println("tata curvv");
    }
}
public class multilevel {
    public static void main(String[] args) {
        Curvv c =new Curvv();
        c.display();
        c.display1();
        c.display2();

    }
}