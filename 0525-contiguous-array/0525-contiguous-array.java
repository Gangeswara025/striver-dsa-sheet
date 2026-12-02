class Solution {
    public int findMaxLength(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int result = 0;
        int prefixsum = 0;
        map.put(0,-1);

        for(int i=0; i<nums.length; i++) {
            if(nums[i] == 0) {
                prefixsum -= 1;
            } else {
                prefixsum += 1;
            }
            if(map.containsKey(prefixsum)) {
                int diff = i - map.get(prefixsum);
                result = Math.max(result, diff);
            } else {
                map.put(prefixsum, i);
            }
        }
        return result;
    }
}