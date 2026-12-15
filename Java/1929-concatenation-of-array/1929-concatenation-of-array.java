class Solution {
    public int[] getConcatenation(int[] nums) {
        int n= nums.length;
        int m[] = new int[2*n];

        for(int i=0 ; i < 2*n ; i++){
            if(i < n){
                m[i] = nums[i];
            }
            else{
                m[i] = nums[i-n];
            }
        }
        return m;
    }
}