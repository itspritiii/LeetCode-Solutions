class Solution {
    public String convert(String s, int numRows) {
        int n = s.length();

        if (numRows == 1 || numRows >= n)
            return s;

        char[] output = new char[n];
        int index = 0;
        int cycle = (numRows - 1) << 1;

        for (int row = 0; row < numRows; row++) {
            int jump1 = cycle - (row << 1);
            int jump2 = row << 1;
            int pos = row;

            if (jump1 == 0 || jump2 == 0) {
                while (pos < n) {
                    output[index++] = s.charAt(pos);
                    pos += cycle;
                }
            } else {
                while (pos < n) {
                    output[index++] = s.charAt(pos);
                    pos += jump1;

                    if (pos >= n)
                        break;

                    output[index++] = s.charAt(pos);
                    pos += jump2;
                }
            }
        }
        return new String(output);
    }
}
