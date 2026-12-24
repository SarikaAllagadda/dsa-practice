class Solution {
    public int findLengthOfLCIS(int[] nums) {
    int left=0;
    int r=1;
    int count=1;
    while(r<nums.length){
        if(nums[r]>nums[r-1]){
            r++;
            count=Math.max(r-left,count);
        }
        else{
            left=r;
            r++;
        }
    }
    return count; 
    }
}