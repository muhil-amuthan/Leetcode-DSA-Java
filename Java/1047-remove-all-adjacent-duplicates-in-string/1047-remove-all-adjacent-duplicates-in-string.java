
class Solution {
    public String removeDuplicates(String s) {
        char[] arr = new char[s.length()];
        int j = 0;
        String ans = "";
        
        for (int i = 0; i < s.length(); i++) {
            if (j > 0 && arr[j - 1] == s.charAt(i)) {
                j--;
            } 
            else {
                arr[j] = s.charAt(i);
                j++;
            }
        }
        for (int i = 0; i < j; i++) {
            ans += arr[i];
        }

        return ans;
    }
}
