class Solution {
    public int[] leftRightDifference(int[] nums) {
        int[] answer = new int[nums.length];
        int leftsum = 0;
        int totalsum = 0;
        for(int x : nums) totalsum+=x;

        for(int i=0; i<nums.length; i++) {
            int rightsum = totalsum - leftsum - nums[i];

            answer[i] = Math.abs(rightsum - leftsum);

            leftsum += nums[i];
        }

        return answer;
    }
}