class Solution {
    public int findUnsortedSubarray(int[] nums) {
        int start = -1;
        int end = -1;
        for(int i=0; i<nums.length-1; i++) {
            if(nums[i] > nums[i+1]) {
                if(start == -1) {
                    start = i;
                }
                end = i + 1;
            }
        }

        if(start == -1)
            return 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int i=start; i<=end; i++) {
            if(nums[i] > max) {
                max = nums[i];
            }
            if(nums[i] < min) {
                min = nums[i];
            }
        }

        while(start > 0 && nums[start-1] > min) {
            start--;
        }
        while(end < nums.length-1 && nums[end+1] < max) {
            end++;
        }

        return end - start + 1;
    }
}