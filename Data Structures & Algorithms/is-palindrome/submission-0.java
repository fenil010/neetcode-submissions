class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();

        for( char c : s.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                sb.append(Character.toLowerCase(c));
            }
        }

        String clear = sb.toString();
        String reversed = new StringBuilder(clear).reverse().toString();

        return clear.equals(reversed);
    }
}
