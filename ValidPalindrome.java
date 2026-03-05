class Solution {
    public boolean isPalindrome(String s) {
        s=s.toLowerCase().replaceAll( "[^a-z0-9]" , "");
        int leng=s.length();
        String rev= "";
        for (int i = leng-1 ; i>=0 ; i--){
            rev = rev + s.charAt(i);
        }
        if (s.equals(rev)){
            return true;
        }
        return false;
        
    }
}