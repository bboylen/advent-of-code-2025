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

        int[][] directions = {
                {-1, -1}, {-1, 0}, {-1, 1},  // up-left, up, up-right
                { 0, -1},          { 0, 1},  // left, right
                { 1, -1}, { 1, 0}, { 1, 1}   // down-left, down, down-right
        };

        int count = 0;

        for (int i = 0; i < input.size(); i++) {
            for (int j = 0; j < input.get(i).length(); j++) {
                if (input.get(i).charAt(j) == '.') {
                    continue;
                }

                int paper_towel_count = 0;

                for (int[] dir : directions) {
                    int new_i = i + dir[0];
                    int new_j = j + dir[1];

                    if (new_i < 0 || new_i >= input.size() || new_j < 0 || new_j >= input.get(i).length() || input.get(new_i).charAt(new_j) == '.') {
                        continue;
                    } else {
                        paper_towel_count++;
                    }
                }

                if (paper_towel_count < 4) {
                    count++;
                }
            }
        }

        System.out.println(count);

//        Part 2

        count = 0;
        boolean modified = true;

        while (modified) {
            modified = false;
            for (int i = 0; i < input.size(); i++) {
                for (int j = 0; j < input.get(i).length(); j++) {
                    if (input.get(i).charAt(j) == '.') {
                        continue;
                    }

                    int paper_towel_count = 0;

                    for (int[] dir : directions) {
                        int new_i = i + dir[0];
                        int new_j = j + dir[1];

                        if (new_i < 0 || new_i >= input.size() || new_j < 0 || new_j >= input.get(i).length() || input.get(new_i).charAt(new_j) == '.') {
                            continue;
                        } else {
                            paper_towel_count++;
                        }
                    }

                    if (paper_towel_count < 4) {
                        count++;
                        StringBuilder sb = new StringBuilder(input.get(i));
                        sb.setCharAt(j, '.');
                        input.set(i, sb.toString());
                        modified = true;
                    }
                }
            }
        }

        System.out.println(count);
    }
}
