package lab7.task3;

public class Fish extends Animal implements Pet {

    private Nameable nameable = new NameableImpl();

    @Override
    public String getName(){
        return nameable.getName();
    }

    @Override
    public void setName(String name){
        nameable.setName(name);
    }

    public Fish() {
    }

    @Override
    public void eat() {
        System.out.println("Fish eat pond scum.");
    }


    @Override
    public void play() {
        System.out.println("Just keep swimming.");
    }

    @Override
    public void walk(){
        System.out.println("Fish walk pond.");
    }
}