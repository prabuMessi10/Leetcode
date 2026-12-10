class Solution {
    public int maxArea(int[] height) {
        int max =0;
        int r =0;
        int l =height.length-1;
        while(r<l){
            max = Math.max(max , Math.min(height[r],height[l])*(l-r));
            if(height[r] > height[l]){
                l--;
            }
            else{
                r++;
            }
        }
        return max;
    }
}
