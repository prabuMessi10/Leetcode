class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] arr = new int[2];
        HashMap<Integer,Integer> help = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int find = target - nums[i];
            if(help.containsKey(find)){
                arr[1] = i+1;
                arr[0] = help.get(find)+1;
                return arr;
            }
            help.put(nums[i],i);
        }
        return arr;
    }
}
