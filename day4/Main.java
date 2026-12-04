package day4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import static java.lang.IO.*;
public class Main {

    public static void main(String[] args) {
        try {
            var lines = Files.readAllLines(Path.of("day4/input.txt"));
            int ans = 0;
            List<Integer> indicies = new ArrayList<>();
            List<Character> chars = new ArrayList<>();
            int max = 0;
            int index = 0;
            for(String line : lines) {
                for (int i = 0; i < line.length(); i++) {
                    char c = line.charAt(i);
                    if (c != '?') {
                        indicies.add(index);
                        chars.add(c);
                        max = index;
                    }
                    index++;
                }
            }
            if(indicies.isEmpty()) ans++;
            for(int size = 1; size <= max; size++) {
                char[] assignments = new char[size];
                int found = 0;
                for(int j = 0; j < indicies.size(); j++) {
                    int current = indicies.get(j);
                    char c = chars.get(j);
                    if(assignments[current%size] != 0x00 && assignments[current%size] != c) break;
                    assignments[current%size] =  c;
                    found++;
                }
                if(found == indicies.size()) {
                    ans += size;
                    break;
                }
            }
            println(ans);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
