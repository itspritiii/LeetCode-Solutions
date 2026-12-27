class Solution {
    public String longestPalindrome(String s) {
        int start = 0;
        int longest = 0;
        int n = s.length();
        for (int center = 0; center < 2 * n - 1; center++) {
            int left = center / 2;
            int right = left + center % 2;
            while (left >= 0 && right < n &&
                   s.charAt(left) == s.charAt(right)) {
                int length = right - left + 1;
                if (length > longest) {
                    start = left;
                    longest = length;
                }
                left--;
                right++;
            }
        }
        return s.substring(start, start + longest);
    }
}
