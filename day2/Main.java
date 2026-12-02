import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Main {

    static enum Waypoint {

        RED,
        ORANGE,
        YELLOW,
        GREEN,
        BLUE,
        VIOLET;
        static Waypoint from(char c) {
            return switch (c) {
                case 'r' -> RED;
                case 'o' -> ORANGE;
                case 'y' -> YELLOW;
                case 'g' -> GREEN;
                case 'b' -> BLUE;
                case 'v' -> VIOLET;
                default -> throw new RuntimeException();
            };
        }
    }
    public static void main(String[] args) {
        try {
            int amount = 0;
            Waypoint current =  Waypoint.RED;
            List<String> lines = Files.readAllLines(Path.of("/home/hamza/coding/java/codingchallenges/adventofcode/2026/input.txt"));
            List<Waypoint> wList = new ArrayList<>();
            for(char c : lines.get(0).toCharArray()) {
                var w = Waypoint.from(c);
                wList.add(w);
            }
            Collections.sort(wList, (a,b) -> {
                if(a == Waypoint.RED || b == Waypoint.RED)
                    return a.compareTo(b);
                return b.compareTo(a);
            });
            for(Waypoint w : wList) {
                int comp = current.compareTo(w);
                if(comp == 0) amount += 6;
                else if(comp > 0) amount += 6 - current.ordinal() + w.ordinal();
                else amount += w.ordinal() - current.ordinal();
                current = w;
            }
            IO.println(amount);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
