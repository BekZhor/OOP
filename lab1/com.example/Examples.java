package lab1.com.example;

public class Examples {
    private static int counter = 0;
    public void Counterplus(){
        counter++;
    }
    public static int getCounter(){
        return counter;
    }
    public static void main(String[] args) {
        Examples obj = new Examples();
        obj.Counterplus();
        System.out.println(obj.getCounter());



    }
}
