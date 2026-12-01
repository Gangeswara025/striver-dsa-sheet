class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int result = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int prefixsum = 0;

        for(int i=0; i<nums.length; i++) {
            prefixsum += nums[i];
            int div = ((prefixsum % k) + k) % k;
            if(map.containsKey(div)) {
                result+=map.get(div);
            }
            map.put(div, map.getOrDefault(div, 0)+1);

        }
        return result;
    }
}