class Solution {
    public int alternatingSum(int[] nums) {
        int abi = nums.length;
        int sum=nums[0];
        for(int i=1 ; i<abi ; i++){
            if(i%2 != 0){
                sum-=nums[i];
            }
            else{
                sum+=nums[i];
            }
        }
        return sum;
    }
}