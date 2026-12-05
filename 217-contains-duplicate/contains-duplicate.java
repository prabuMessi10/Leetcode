class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> ans = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(!ans.add(nums[i]))
            return true;
        }
        return false;
    }
}
