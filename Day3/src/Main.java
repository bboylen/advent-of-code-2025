import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        String filePath = "input.txt";

        List<String> input = new ArrayList<String>();
        try {
            input = Files.readAllLines(Paths.get(filePath));
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        }

        int sum = 0;
        for (String line : input) {
            int max = -1;
            int maxPosition = 0;
            for (int i = 0; i < line.length() - 1; i++) {
                int currNum = Character.getNumericValue(line.charAt(i));
                if (currNum > max) {
                    max = currNum;
                    maxPosition = i;
                }
                if (currNum == 9) break;
            }
            int secondMax = -1;
            for (char c : line.substring(maxPosition + 1).toCharArray()) {
                int currNum = Character.getNumericValue(c);
                if (currNum > secondMax) secondMax = currNum;
                if (currNum == 9) break;
            }
        sum += Integer.parseInt("" + max + secondMax);
        }
        System.out.println(sum);

        long sum2 = 0;
        for (String line : input) {
            List<Integer> digits = new ArrayList<Integer>();
            int start = 0;
            for (int i = 0; i < 12; i++) {
                int currMax = -1;
                for (int j = start; j < line.length() - (11 - i); j++) {
                    int currNum = Character.getNumericValue(line.charAt(j));
                    if (currNum > currMax) {
                        currMax = currNum;
                        start = j + 1;
                    }
                }
                digits.add(currMax);
            }
            StringBuilder sb = new StringBuilder();
            for (int n : digits) {
                sb.append(n);
            }
            sum2 += Long.parseLong(sb.toString());
        }
        System.out.println(sum2);
    }
}


