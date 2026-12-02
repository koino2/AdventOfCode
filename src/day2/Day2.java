package day2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class Day2 {

    public static String waypointOrderString = "roygbv";
    public static char[] waypointOrder = waypointOrderString.toCharArray();

    public static void main(String[] args) throws FileNotFoundException {
        File inputFile = new File("src/day2/input.txt");

        String input;

        Scanner scanner = new Scanner(inputFile);
        input = scanner.next();

        char[] inputChars = input.toCharArray();

        System.out.println(Arrays.toString(inputChars));

        char currentColor = 'r';

        int distance = 0;

        for (char inputChar : inputChars){
            distance += findDistance(currentColor, inputChar);
            currentColor = inputChar;
        }

        System.out.println(distance);
    }

    public static int findDistance(char currentColor, char targetColor){
        char[] chars = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv".toCharArray();
        int distance = 0;
        boolean started = false;
        for (char color : chars){
            if (color == currentColor && !started){
                started = true;
                continue;
            }
            if (started) distance += 1;
            if (color == targetColor) break;
        }
        return distance;
    }
}
