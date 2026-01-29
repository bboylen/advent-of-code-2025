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
        int position = 50;
        int zeroCount = 0;
        for (String move : input) {
            char direction = move.charAt(0);
            int ticks = Integer.parseInt(move.substring(1));
            if (direction == 'L') {
                position = Math.floorMod(position - ticks, 100);
            } else if (direction == 'R') {
                position = (position + ticks) % 100;
            }
            if (position == 0) zeroCount++;
        }
        System.out.println("Zero:" + zeroCount);

        position = 50;
        zeroCount = 0;
        for (String move : input) {
            char direction = move.charAt(0);
            int ticks = Integer.parseInt(move.substring(1));
            if (direction == 'L') {
                int diff = position - ticks;
                if (diff <= 0) {
                    zeroCount += (Math.abs(diff) / 100) + 1;
                }
                if (ticks > position) {
                    zeroCount += (ticks - position - 1) / 100 + 1;
                }
                position = Math.floorMod(position - ticks, 100);
            } else if (direction == 'R') {
                int sum = position + ticks;
                if (sum >= 100) {
                    zeroCount += sum / 100;
                }
                position = sum % 100;
            }
        }
        System.out.println("Zero:" + zeroCount);
    }

}
