class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;
        int[] arr=new int[matrix.length*matrix[0].length];
        int m=0;

        while(top<=bottom && left <= right){
            for(int i=left ; i<=right ; i++){
                arr[m]=matrix[top][i];
                m++;
            }
            top++;

            for(int i=top ;i<=bottom ;i++){
                arr[m]=matrix[i][right];
                m++;
            }
            right--;

            if(top<=bottom){
                for(int i=right ; i>=left ; i--){
                    arr[m]=matrix[bottom][i];
                    m++;
                }
                bottom--;
            }
            if(left <= right){
                for(int i=bottom ; i>=top ; i--){
                    arr[m] = matrix[i][left];
                    m++;
                }
                left++;
            }
        }
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            list.add(arr[i]);
        }
        return list;
    }
}