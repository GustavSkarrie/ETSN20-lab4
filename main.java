import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class main {
    public static void main(String[] args) throws FileNotFoundException
    {
        Scanner s = new Scanner(System.in);
        String[] inputs = s.nextLine().split(" ");
        
        if (inputs.length == 3 && inputs[0].toLowerCase().equals("search")) {
            String searchString = inputs[1].toLowerCase();

            Scanner fileScanner = new Scanner(new File(inputs[2]), StandardCharsets.UTF_8.name());
            
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();

                if (line.toLowerCase().contains(searchString))
                    System.out.println(line);
            }

            fileScanner.close();
        }
    }
}
