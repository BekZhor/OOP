package lab7.task3;

public class Cat extends Animal implements Pet {
    
    private Nameable nameable = new NameableImpl();

    private Ambulatory ambulatory;
    
    public Cat() {
        nameable.setName("Fluffy");
        ambulatory = new AmbulatoryImpl(4);
    }
    
    public Cat(String name) {
        nameable.setName(name);
        ambulatory = new AmbulatoryImpl(4);
    }

    @Override
    public void eat() {
        System.out.println("Cats like to eat spiders and fish.");
    }

    @Override
    public String getName() {
        return nameable.getName();
    }

    @Override
    public void setName(String name) {
        nameable.setName(name);
    }

    @Override
    public void walk(){
        ambulatory.walk();

    }
    @Override
    public void play() {
        System.out.println(nameable.getName() + " likes to play with string.");
    }
    
}