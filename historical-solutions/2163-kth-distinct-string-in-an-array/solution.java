import java.util.*;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new HashMap<>();

        for (String word : arr) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        for (String word : arr) {
            if (freq.get(word) == 1) {
                k--;

                if (k == 0) {
                    return word;
                }
            }
        }

        return "";
    }
}
