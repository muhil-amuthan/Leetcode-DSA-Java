class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String x = "";

        for(int i = 0; i < words.length; i++) {
            x = x + words[i];

            if(x.equals(s)) {
                return true;
            }

            if(x.length() > s.length()) {
                return false;
            }
        }

        return false;
    }
}