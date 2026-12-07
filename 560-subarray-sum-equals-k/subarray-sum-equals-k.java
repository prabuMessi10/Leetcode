class Solution {
    public int subarraySum(int[] nums, int k) {
        int ans =0;
        for(int i=0;i<nums.length;i++){
            int sum=0;
            int j = i;
            while(j<nums.length){
                sum+=nums[j];
                if(sum == k){
                    ans++;
                }
                j++;
            }
            }
            return ans;
        }
    }
