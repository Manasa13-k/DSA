class Solution {
    public void moveZeroes(int[] nums) {
        int in=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                int t=nums[i];
                nums[i]=nums[in];
                nums[in]=t;
                in++;
            }
        }
    }
}