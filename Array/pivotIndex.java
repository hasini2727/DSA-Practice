// Problem: Pivot Index (LeetCode 724)
// Pattern: Prefix Sum / Running sum
// Time: O(n) | Space: O(1)
// Signal: Need to compare the sum of elements on the left and right of each index? Calculate the total sum first, then maintain left and right sums while traversing the array.
class Solution {
    public int pivotIndex(int[] nums) {
        int n = nums.length;
        int left, right = 0;

        for(int i = 0; i < n; i++) {
            right += nums[i];
        }

        left = 0;
        for(int i = 0; i < n; i++) {
            right -= nums[i];
            if(left == right) {
                return i;
            }
            left += nums[i];
        }

        return -1;
    }
}