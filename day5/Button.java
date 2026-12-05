package day5;

import java.util.regex.Pattern;

sealed interface Button permits Append, Change, Cut, Div, Mul, Oct {
    int apply(int value);
}
record Append(int value) implements Button {
    static final Pattern P = Pattern.compile("(\\d)");

    public int apply(int val) {
        return val * 10 + value;
    }
}
record Mul(int value) implements Button {
    static final Pattern P = Pattern.compile("\\*(\\d+)");

    public int apply(int val) {
        return val * value;
    }
}
record Div(int value) implements Button {
    static final Pattern P = Pattern.compile("/(\\d+)");
    public int apply(int val) {
        return val / value;
    }
}
record Change(int from, int to) implements Button {
    static final Pattern P = Pattern.compile("(\\d)->(\\d)");
    public int apply(int val) {
        if (val == 0) return from == 0 ? to : 0;
        int res = 0, mul = 1;
        for (int v = val; v > 0; v /= 10, mul *= 10) {
            int d = v % 10;
            res += (d == from ? to : d) * mul;
        }
        return res;
    }
}
record Oct() implements Button {
    static final Pattern P = Pattern.compile("oct");
    public int apply(int val) {
        int res = 0, mul = 1;
        for (int v = val; v > 0; v /= 8, mul *= 10) {
            res += (v % 8) * mul;
        }
        return res;
    }
}
record Cut() implements Button {
    static final Pattern P = Pattern.compile("bksp");
    public int apply(int val) {
        return val / 10;
    }
}