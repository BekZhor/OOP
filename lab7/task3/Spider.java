package lab7.task3;

public class Spider extends Animal {

    private Ambulatory ambulatory ;
    
    public Spider() {
        ambulatory = new AmbulatoryImpl(8);
    }
    @Override
    public void walk(){
        ambulatory.walk();
    }

    @Override
    public void eat() {
        System.out.println("The spider eats a fly.");
    }
    
}