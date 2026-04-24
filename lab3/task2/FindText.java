package lab3.task2;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FindText {

    private String fileName = "C:\\Users\\Lenovo\\Documents\\Coding\\OOP\\lab3\\task2\\gettys.html";
    private Pattern pattern;
    private Matcher m;

    public static void main(String[] args) {
        FindText find = new FindText();
        find.run();
    }



    public void run() {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line = "";
            int c = 1;
            //pattern = Pattern.compile("<h4>");
            //pattern = Pattern.compile("\\bto\\b");
            //pattern = Pattern.compile("^\\s.{4}");
            //pattern = Pattern.compile("^<[p|d]");
            pattern = Pattern.compile("^</.*>$");
            while ((line = reader.readLine()) != null) {
                m = pattern.matcher(line);
                if (m.find()) {
                    System.out.println(" " + c + " " + line);
                }
                c++;
            }

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
