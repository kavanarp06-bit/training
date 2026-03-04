package day4;
class Human1 {
    void eat() {
        System.out.println("Human eats Pani puri");
    }
}
class Shakthiman extends Human1{
    void saveWorld(){
        System.out.println("saving the world");
    }
}
class Gangadhar extends Human1{
    void earn(){
        System.out.println("Gangadhar works as a reporter");
    }
}
public class Hierachial {
    public static void main(String[] args) {
        Shakthiman s=new Shakthiman();
        s.eat();
        s.saveWorld();
        Gangadhar g=new Gangadhar();
        g.eat();
        g.earn();


    }
}