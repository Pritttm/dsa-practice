class Solution {
    public void rotate(int[] nums, int k) {
        
        k%=nums.length;

        shift(nums,0,nums.length-1);
        shift(nums,0,k-1);
        shift(nums,k,nums.length-1);
    }
    private void shift(int nums[],int l,int r){
        while(l<r){
            int temp=nums[l];
            nums[l]=nums[r];
            nums[r]=temp;
            l++;
            r--;
        }
    }
}