class Solution {
    public boolean rotateString(String s, String goal) {
        if (s.length() != goal.length()){
            return false;
        }
        String newstr = s+s;
        if (!newstr.contains(goal)){
            return false;
        }else{
            return true;

        }
        
        
        
    }
}