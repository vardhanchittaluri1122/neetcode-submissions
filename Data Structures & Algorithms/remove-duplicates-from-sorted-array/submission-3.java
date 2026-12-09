class Solution {
    public int removeDuplicates(int[] nums) {
        int l=0,r=1,i=0;
        for(r=1;r<nums.length;r++){
            if(nums[l]!=nums[r]){
              nums[i]=nums[l];
              i++;
              l=r;  
            }
        }
        nums[i]=nums[l];
        return i+1;
    }
}