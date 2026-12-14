class Solution {
    public int findNumbers(int[] nums) {
        int a = 0;
        int b= 0 ;
        for(int i=0 ; i< nums.length ; i++){
            b=String.valueOf(nums[i]).length();

            if(b%2 ==0){
                a++;
            }
        }
        return a;
    }
}