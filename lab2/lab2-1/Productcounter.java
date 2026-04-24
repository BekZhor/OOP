package lab2;

import java.util.Map;
import java.util.TreeMap;
import java.util.HashMap;


public class Productcounter {
    private Map<String, Long> productCountMap = new HashMap<>();
    private Map<String, String> productNames = new TreeMap<>();

    public Productcounter(Map productNames) {
        this.productNames = productNames;

    }

    public void processList(String[] list) {
        long count = 0;
        for (String itemNumber : list) {
            if (productCountMap.containsKey(itemNumber)) {
                count = productCountMap.get(itemNumber);
                count++;
                Long a = Long.valueOf(count);
                productCountMap.put(itemNumber, a);
            } else {
                Long b = Long.valueOf(1);
                productCountMap.put(itemNumber, b);
            }
        }


    }

    public void printReport() {
        System.out.println("===Report===");
        for (String keys : productNames.keySet()) {
            System.out.print("Name:" + keys);
            System.out.println("\t\tCount:" + productCountMap.get(productNames.get(keys)));
        }

    }

    public static void main(String[] args) {

        String[] parts = new String[]{"1S01", "1S01", "1S01", "1S01", "1S01", "1S02", "1S02", "1S02", "1H01", "1H01", "1S02", "1S01", "1S01", "1H01", "1H01", "1H01", "1S02", "1S02", "1M02", "1M02", "1M02"};
        Map<String, String> productNames = new TreeMap<>();
        productNames.put("Blue Polo Shirt", "1S01");
        productNames.put("Black Polo Shirt", "1S02");
        productNames.put("Red Ball Cap", "1H01");
        productNames.put("Duke Mug   ", "1M02");

        Productcounter pc1 = new Productcounter(productNames);
        pc1.processList(parts);
        pc1.printReport();
    }
}
