class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0;
        int currentSum = 0;
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) {
            // Window ko expand karein
            currentSum += nums[right];

            // Jab tak sum >= target hai, window ko shrink karein taaki minimum length mile
            while (currentSum >= target) {
                minLength = Math.min(minLength, right - left + 1);
                currentSum -= nums[left];
                left++;
            }
        }

        // Agar koi valid subarray nahi mila toh 0 return karein
        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }
}
