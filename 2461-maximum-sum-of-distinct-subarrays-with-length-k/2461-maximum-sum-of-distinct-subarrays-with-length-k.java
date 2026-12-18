class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        // Marked line: Initializes a HashSet to track unique elements in the current window
        Set<Integer> set = new HashSet<>();
        
        long curSum = 0, maxSum = 0;
        int left = 0;
        
        for (int right = 0; right < nums.length; right++) {
            // Shrink the window from the left if nums[right] is already in the set
            // OR if the window has already reached size k
            while (set.contains(nums[right]) || set.size() == k) {
                set.remove(nums[left]);
                curSum -= nums[left];
                left++;
            }
            
            // Add the new right element to the window
            curSum += nums[right];
            set.add(nums[right]);
            
            // If the window has exactly k distinct elements, update maxSum
            if (set.size() == k) {
                maxSum = Math.max(curSum, maxSum);
            }
        }
        
        return maxSum;
    }
}
