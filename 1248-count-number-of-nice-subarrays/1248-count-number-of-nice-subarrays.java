class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return(atMostk(nums, k) - atMostk(nums, k-1));
    }


    public int atMostk(int[] nums, int k) {
        int result = 0;
        int oddcount = 0;
        int left = 0;

        for(int right=0; right<nums.length; right++) {
            if(nums[right] % 2 != 0) {
                oddcount+=1;
            }

            while(oddcount > k) {
                if(nums[left] % 2 != 0){
                    oddcount-=1;
                }
                left+=1;
            }

            result += right - left + 1;
        }
        return result;
    }

    
}