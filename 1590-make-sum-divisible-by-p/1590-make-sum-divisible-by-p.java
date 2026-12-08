class Solution {
    public int minSubarray(int[] nums, int p) {
        // int sum = 0;    
        // for(int i=0; i<nums.length; i++){
        //     sum+=nums[i];
        // }
        // if(sum % p == 0) return 0;
        // int rem = sum%p;

        // int minlength = Integer.MAX_VALUE;
        // for(int i=0; i<nums.length; i++) {
        //     int sub = 0;
        //     for(int j=i; j<nums.length; j++) {
        //         sub+=nums[j];
        //         if((sum-sub)%p==0) {
        //             int length = j - i + 1;
        //             minlength = Math.min(minlength, length);
        //         }
        //     }
        // }
        // return minlength;

        HashMap<Long, Integer> map = new HashMap<>();
        map.put(0L, -1);
        long prefixsum = 0;
        int mincount = Integer.MAX_VALUE;
        long sum = 0;

        for(int i=0; i<nums.length; i++) {
            sum+=nums[i];
        }

        long rem = sum % p;

        if (rem == 0) return 0;

        for (int j = 0; j < nums.length; j++) {
            prefixsum += nums[j];

            long current = prefixsum % p;
            long needed = (current - rem + p) % p;

            if (map.containsKey(needed)) {
                int length = j - map.get(needed);
                mincount = Math.min(mincount, length);
            }

            map.put(current, j);
        }
        return mincount == nums.length ? -1 : mincount;
    }
}