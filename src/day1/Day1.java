package day1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Day1 {

    public static String path = "src/day1/input.txt";
    public static void main(String[] args) throws FileNotFoundException {
        File input = new File(path);

        HashMap<Integer, Integer> map = new HashMap<>();

        List<Integer> keys = new ArrayList<>();

        Scanner scanner = new Scanner(input);
        while (scanner.hasNextInt()){
            int value = scanner.nextInt();
            keys.add(value);
            if (map.containsKey(value)){
                int oldval = map.get(value);
                map.remove(value);
                map.put(value, oldval+1);
            } else {
                map.put(value, 1);
            }
        }

        int l1 = -1;
        int l2 = -1;
        int l3 = -1;

        for (int i = 0; i < keys.size(); i++) {
            if (map.get(keys.get(i)) > l1){
                l1 = map.get(keys.get(i));
            }
            else if (map.get(keys.get(i)) > l2){
                l2 = map.get(keys.get(i));
            }
            else if (map.get(keys.get(i)) > l3){
                l3 = map.get(keys.get(i));
            }
        }

        System.out.println(l1*l2*l3);
    }

}
