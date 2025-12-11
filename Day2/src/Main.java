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
        long sum = 0;
        for (String line : input) {
            for (String range : line.split(",")) {
                RangeProcessor processor = new RangeProcessor(range);
                List<Long> invalidIds = processor.determineInvalidIds();
                sum += invalidIds.stream().mapToLong(Long::longValue).sum();
            }
        }
        System.out.println("Part1:" + sum);

        sum = 0;
        for (String line : input) {
            for (String range : line.split(",")) {
                RangeProcessor processor = new RangeProcessor(range);
                List<Long> invalidIds = processor.determineInvalidIds2();
                sum += invalidIds.stream().mapToLong(Long::longValue).sum();
            }
        }
        System.out.println("Part 2" + sum);
        RangeProcessor test = new RangeProcessor("2121212118-2121212124");
        System.out.println(test.determineInvalidIds2());
    }
}

class RangeProcessor {
    String range;
    long bottom;
    long top;

    public RangeProcessor(String range) {
        this.range = range;
        String[] splitRange = range.split("-");
        bottom = Long.parseLong(splitRange[0]);
        top = Long.parseLong(splitRange[1]);
    }

    public List<Long> determineInvalidIds() {
        List<Long> invalidIds = new ArrayList<Long>();
        for (long i = bottom; i <= top; i++ ) {
            if (isIdInvalid(i)) {
                invalidIds.add(i);
            }
        }
//        System.out.println(invalidIds);
        return invalidIds;
    }

    public boolean isIdInvalid(long id) {
        String stringId = Long.toString(id);
        if (stringId.length() % 2 != 0) return false;

        return stringId.substring(0, stringId.length() / 2).equals(stringId.substring(stringId.length() / 2));
    }

    public boolean isIdInvalid2(long id) {
        String stringId = Long.toString(id);
        int len = stringId.length();

        // Try each possible pattern length from 1 to len/2
        for (int patternLen = 1; patternLen <= len / 2; patternLen++) {
            // Pattern must divide evenly into total length
            if (len % patternLen != 0) continue;

            String pattern = stringId.substring(0, patternLen);
            boolean matches = true;

            for (int i = patternLen; i < len; i += patternLen) {
                if (!stringId.substring(i, i + patternLen).equals(pattern)) {
                    matches = false;
                    break;
                }
            }

            if (matches) return true;
        }

        return false;
    }

    public List<Long> determineInvalidIds2() {
        List<Long> invalidIds = new ArrayList<Long>();
        for (long i = bottom; i <= top; i++) {
            if (isIdInvalid2(i)) {
                invalidIds.add(i);
            }
        }
        return invalidIds;
    }
}

