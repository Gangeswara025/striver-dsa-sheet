class Solution {
    public int minOperations(int[] nums, int x) {
        int left = 0;
        int maxcount = -1;
        int totalsum = 0;
        int sum = 0;
        for(int y : nums) {
            totalsum+=y;
        }
        int target = totalsum - x;
            if(target < 0) {
                return -1;
            }
            if(target == 0) {
                return nums.length;
            }
        for(int right=0; right<nums.length; right++) {
            sum+=nums[right];

            while(sum > target) {
                sum-=nums[left];
                left++;
            }    
            if(sum == target) {
                int length = right - left + 1;
                maxcount = Math.max(maxcount, length);
            } 

        }
        if(maxcount == 0) {
            return -1;
        }
        return maxcount == -1 ? -1 : nums.length - maxcount;
    }
}