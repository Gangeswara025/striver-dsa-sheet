class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);
        int prefixsum = 0;

        for(int i=0; i<nums.length; i++) {
            prefixsum += nums[i];
            int multiple = prefixsum % k;
            if(map.containsKey(multiple)) {
                int length = i - map.get(multiple);
                if(length >= 2) {
                    return true;
                }
            } else {
                map.put(multiple, i);
            }
        }
        return false;
    }
}