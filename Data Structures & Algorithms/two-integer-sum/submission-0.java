class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++) {
            hm.put(nums[i],i);
        }
        int val,diff;
        for(int i=0;i<nums.length;i++) {
            diff=target-nums[i];
            if(hm.containsKey(diff) && hm.get(diff)!=i) {
                return new int[] {i,hm.get(diff)};
            }
        }
        return new int[] {};
    }
}
