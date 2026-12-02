package day1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;
import java.util.stream.Collectors;

public class Day1v2 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("src/day1/input.txt");

        List<Integer> inputs = new ArrayList<>();

        Scanner scanner = new Scanner(file);
        while (scanner.hasNextInt()){
            inputs.add(scanner.nextInt());
        }

        HashMap<Integer, Integer> commons = new HashMap<>();

        for (int key : inputs) {
            if (commons.containsKey(key)){
                commons.replace(key, commons.get(key)+1);
            } else {
                commons.put(key, 1);
            }
        }

        Map<Integer, Integer> sortedDescending = commons.entrySet().stream().sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed()).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (oldValue, newValue) -> oldValue, LinkedHashMap::new ));

        int l1 = new ArrayList<>(sortedDescending.keySet()).get(0);
        int l2 = new ArrayList<>(sortedDescending.keySet()).get(1);
        int l3 = new ArrayList<>(sortedDescending.keySet()).get(2);

        System.out.println(l1 * l2 * l3);
    }
}
