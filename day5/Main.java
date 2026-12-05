package day5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    static Set<Integer> nums = new HashSet<>();
    public static void main(String[] args){
        try {
            String line = Files.readAllLines(Path.of("day5/input.txt")).getFirst();
            String[] split = line.split(" ");
            List<Button> buttons = new ArrayList<>();
            for(String t : split) {
                buttons.add(parse(t.substring(1, t.length() - 1)));
            }
            pemrs(buttons,0);
            int ans = 0;
            for(int num : nums) {
                ans += num;
            }
            IO.println(ans);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    static void pemrs(List<Button> buttons, int value) {
        if(nums.contains(value)) return;
        nums.add(value);
        for(Button button : buttons) {
            int val = button.apply(value);
            if(val > 9999) continue;
            pemrs(buttons,val);
        }
    }
    static Button parse(String t) {
        Matcher m;
        if ((m = Append.P.matcher(t)).matches()) return new Append(Integer.parseInt(m.group(1)));
        if ((m = Mul.P.matcher(t)).matches()) new Mul(Integer.parseInt(m.group(1)));
        if ((m = Div.P.matcher(t)).matches()) new Div(Integer.parseInt(m.group(1)));
        if ((m = Change.P.matcher(t)).matches()) return new Change(Integer.parseInt(m.group(1)),
                Integer.parseInt(m.group(2)));
        if (Oct.P.matcher(t).matches()) new Oct();
        if (Cut.P.matcher(t).matches()) new Cut();
        throw new IllegalArgumentException("Unknown button: " + t);
    }
}
