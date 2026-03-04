package day5;
abstract class Shape{
   abstract void draw();
   void area(){
       System.out.println("area of a shape");
   }
}
class Circle extends Shape{
    void draw(){
        System.out.println("drawing a circle");
    }
}
public class AbstractionDemo {
    public static void main(String[] args) {
        Shape s=new Circle();
        s.draw();
        s.area();

    }
}