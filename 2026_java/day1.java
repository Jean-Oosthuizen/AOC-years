import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.HashMap;


public class day1 { 

    public static void main(String[] args) throws IOException{ 
        // read lines into a string array
        String[] lines = Files.readAllLines(Paths.get("input1.txt")).toArray(new String[0]);
        int id = 0;

        // create hashmap of key and counter
        HashMap<Integer, Integer> tallys = new HashMap<>();

        // tally up counts
        for( int i = 0; i < lines.length; i++){
            id = Integer.parseInt(lines[i]);
            if(tallys.get(id) == null){
                tallys.put(id, 1);
            }else{
                tallys.put(id, tallys.get(id) + 1);
            }
        }

        // loop through keys and sort them
        Integer[] keys = tallys.keySet().toArray(new Integer[0]);
        for (int i = 0; i < keys.length; i++) {
            for (int j = 0; j < keys.length - i - 1; j++) {
                if (tallys.get(keys[j]) < tallys.get(keys[j + 1])) {
                    int temp = keys[j];
                    keys[j] = keys[j + 1];
                    keys[j + 1] = temp;
                }
            }
        }

        // Print sorted results
        System.out.println("Part 1: " + (keys[0] * keys[1] * keys[2]));
        System.out.println("Part 2: " + (keys[keys.length - 1] * keys[keys.length - 2] * keys[keys.length - 3]));
    }
}