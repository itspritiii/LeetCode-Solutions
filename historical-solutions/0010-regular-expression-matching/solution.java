class Solution {
    public boolean isMatch(String s, String p) {
        int n = p.length();
        int stars = 0;
        int repeat = 0;

        int[] match = new int[26];

        for (int i = 0; i < n; i++) {
            char ch = p.charAt(i);

            if (ch == '*')
                continue;

            int bit = 1 << i;

            if (ch == '.') {
                for (int j = 0; j < 26; j++)
                    match[j] |= bit;
            } else {
                match[ch - 'a'] |= bit;
            }

            if (i + 1 < n && p.charAt(i + 1) == '*') {
                stars |= bit;
                repeat |= bit;
            }
        }

        int active = expand(1, stars);

        for (int i = 0; i < s.length(); i++) {
            int valid = active & match[s.charAt(i) - 'a'];

            active = (valid & repeat)
                   | ((valid & ~repeat) << 1);

            if (active == 0)
                return false;

            active = expand(active, stars);
        }

        return (active & (1 << n)) != 0;
    }

    private int expand(int state, int stars) {
        int previous;

        do {
            previous = state;
            state |= (state & stars) << 2;
        } while (state != previous);

        return state;
    }
}
