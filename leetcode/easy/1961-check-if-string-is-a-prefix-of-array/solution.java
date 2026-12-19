class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String current = "";
        
        for (int i = 0; i < words.length; i++) {
            current = current + words[i];
            
            if (current.equals(s)) {
                return true;
            }
            
            if (current.length() > s.length()) {
                return false;
            }
        }
        
        return false;
    }
}
