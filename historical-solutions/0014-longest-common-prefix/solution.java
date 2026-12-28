class Solution {
    public String longestCommonPrefix(String[] strs) {
        String base = strs[0];
        int limit = base.length();

        for (int i = 1; i < strs.length && limit > 0; i++) {
            String current = strs[i];

            if (current.length() < limit)
                limit = current.length();

            int j = 0;

            while (j < limit &&
                   base.charAt(j) == current.charAt(j)) {
                j++;
            }

            limit = j;
        }

        return base.substring(0, limit);
    }
}
