class Solution {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int best = 0;

        while (left < right) {
            int h1 = height[left];
            int h2 = height[right];

            int level = h1 < h2 ? h1 : h2;
            int area = level * (right - left);

            if (area > best)
                best = area;

            while (left < right && height[left] <= level)
                left++;

            while (left < right && height[right] <= level)
                right--;
        }

        return best;
    }
}
