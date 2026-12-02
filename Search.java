import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Search {

    public static void main(String[] args) {
        // Aufruf: java Search <pattern> <file>
        if (args.length != 2) {
            System.err.println("Usage: java Search <pattern> <file>");
            System.exit(1);
        }

        String pattern = args[0];
        String fileName = args[1];

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains(pattern)) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error: could not read file " + fileName);
        }
    }
}
