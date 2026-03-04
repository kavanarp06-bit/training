package day5;
interface Superman {
    void fly();
}
interface WonderWomen {
    void fightCrime();
}
class DC implements Superman, WonderWomen{
    public void fly(){
        System.out.println("superman files");
    }
    @Override
   public void fightCrime(){
        System.out.println("wonderwoman fights crime");
    }
}
public class MultipleInheritance {
    public static void main(String[]args){
        DC hero=new DC();
        hero.fightCrime();
        hero.fightCrime();
        hero.fly();
    }
}
