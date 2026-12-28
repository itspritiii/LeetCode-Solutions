class Solution {
    public String intToRoman(int num) {
        char[] result = new char[15];
        int pos = 0;

        while (num >= 1000) {
            result[pos++] = 'M';
            num -= 1000;
        }

        pos = encode(result, pos, num / 100, 'C', 'D', 'M');
        pos = encode(result, pos, num / 10 % 10, 'X', 'L', 'C');
        pos = encode(result, pos, num % 10, 'I', 'V', 'X');

        return new String(result, 0, pos);
    }

    private int encode(char[] result, int pos, int digit,
                       char one, char five, char ten) {

        if (digit == 9) {
            result[pos++] = one;
            result[pos++] = ten;
        } else if (digit == 4) {
            result[pos++] = one;
            result[pos++] = five;
        } else {
            if (digit >= 5) {
                result[pos++] = five;
                digit -= 5;
            }

            while (digit-- > 0)
                result[pos++] = one;
        }

        return pos;
    }
}
