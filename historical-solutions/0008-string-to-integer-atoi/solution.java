class Solution {
    public int myAtoi(String s) {
        int pos = 0, n = s.length();
        int sign = 1, number = 0, digits = 0;

        while (pos < n && s.charAt(pos) == ' ')
            pos++;

        if (pos < n) {
            char ch = s.charAt(pos);

            if (ch == '-' || ch == '+') {
                sign = ch == '-' ? -1 : 1;
                pos++;
            }
        }

        while (pos < n && s.charAt(pos) == '0')
            pos++;

        while (pos < n) {
            int d = s.charAt(pos++) - '0';

            if (d < 0 || d > 9)
                break;

            if (++digits < 10) {
                number = number * 10 + d;
                continue;
            }

            if (digits > 10 || number > 214748364 ||
                (number == 214748364 && d > 7)) {

                return sign == 1
                    ? Integer.MAX_VALUE
                    : Integer.MIN_VALUE;
            }

            number = number * 10 + d;
        }

        return sign * number;
    }
}
