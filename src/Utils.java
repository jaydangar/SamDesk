import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Utils {
    public static List<List<Integer>> generateListFromFile() throws NumberFormatException, IOException {
        List<List<Integer>> data = new ArrayList<>();

        BufferedReader reader = null;

        try {
            reader = new BufferedReader(new FileReader(new File("src/test.txt")));
        } catch (FileNotFoundException e) {
            System.err.println("File not found: test.txt");
            e.printStackTrace();
        }

        String line;

        while ((line = reader.readLine()) != null && !line.trim().isEmpty()) {
            List<Integer> row = new ArrayList<>();
            for (String token : line.trim().split("\\s+")) {
                row.add(Integer.parseInt(token));
            }
            data.add(row);
        }

        return data;
    }
}
