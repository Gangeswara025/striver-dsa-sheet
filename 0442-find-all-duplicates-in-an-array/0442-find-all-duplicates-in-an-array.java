class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();

        Set<Integer> st = new HashSet<>();

        for(int i=0; i<nums.length; i++) {
            if(st.contains(nums[i])) {
                list.add(nums[i]);
            }
            else {
                st.add(nums[i]);
            }
        }
        return list;
    }
}