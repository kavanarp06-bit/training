package day5;
class Student{
    private String name;
    private int age;
    public void setName(String name) {
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        if(age>0){
            this.age=age;
        }
        else{
            System.out.println("invalid age");
        }
    }
    public int getAge(){
        return age;
    }
}
public class EncapsulationDemo {
    public static void main(String[] args){
        Student s=new Student();
        s.setName("Kiranchand");
        s.setAge(26);
        System.out.println("name:"+s.getName());
        System.out.println("age:"+s.getAge());
        s.setAge(-10);
    }
}
