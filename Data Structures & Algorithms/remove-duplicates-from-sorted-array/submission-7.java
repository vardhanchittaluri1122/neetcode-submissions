class Solution {
    public int removeDuplicates(int[] nums) {
        int r=1,i=0;
        for(r=1;r<nums.length;r++){
            if(nums[r-1]!=nums[r]){
              nums[i++]=nums[r-1];  
            }
        }
        nums[i]=nums[r-1];
        return i+1;
    }
}