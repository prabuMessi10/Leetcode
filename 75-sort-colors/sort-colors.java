class Solution {
    public void sortColors(int[] nums) {
        int curr =0;
        int pre = 0;
        int last = nums.length-1;
        // while(nums[curr] == 0){
        //     curr++;
        //     pre++;
        // }
        // while(nums[last] == 2){
        //     last--;
        // }
        while(curr <= last){
            if(nums[curr] == 2){
                nums[curr] = nums[last];
                nums[last] = 2;
                last--;
            }
            else if(nums[curr] == 0){
                nums[curr] = nums[pre];
                nums[pre] = 0;
                curr++;
                pre++;
            }
            else{
                curr++;
            }
        }
    }
}
