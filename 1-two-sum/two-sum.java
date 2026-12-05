class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] arr = new int[2];
        HashMap<Integer,Integer> help = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            help.put(nums[i],i);
        }
        for(int i=0;i<nums.length;i++){
            if(help.containsKey(target-nums[i]) && i != help.get(target-nums[i])){
                arr[0] = i;
                arr[1] = help.get(target-nums[i]);
                return arr;
            }
        }
        
        return arr;
    }
}
