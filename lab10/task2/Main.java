package lab10.task2;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ThreadLocalRandom;

public class Main {

    public static void main(String[] args) {
        int arraySize = 1_000_000;
        int threshold = 10_000;

        int[] data = new int[arraySize];

        ForkJoinPool fjPool = new ForkJoinPool();




        RandomArrayAction action = new RandomArrayAction(data, 0, data.length - 1, threshold);
        fjPool.invoke(action);


        FindMaxTask findMaxTask = new FindMaxTask(data, 0, data.length - 1, threshold);
        int max = fjPool.invoke(findMaxTask);

        System.out.println("Максимальное значение: " + max);
    }

}
