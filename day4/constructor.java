package day4;

public class constructor {
    String Name;
    constructor(){
        this("kavana");
        System.out.println("default constructor gets called");
    }
    constructor(String Name){
       // this();
        this.Name=Name;
    }
    void display(){
        System.out.println(Name);
    }
    public static void main(String[] args) {
        constructor c1=new constructor();
        c1.display();
    }
}