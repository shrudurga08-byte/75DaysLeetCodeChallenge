class Solution {
    public boolean isPalindrome(String s) {

        StringBuilder cleaned = new StringBuilder();

        for(int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if(Character.isLetterOrDigit(ch)) {
                cleaned.append(Character.toLowerCase(ch));
            }
        }

        return reverse(0, cleaned.length() - 1, cleaned.toString().toCharArray());
    }

    public boolean reverse(int l, int r, char[] ch) {

        if(l >= r) {
            return true;
        }
        else {
            if(ch[l] == ch[r]) {
                return reverse(l + 1, r - 1, ch);
            }
            else {
                return false;
            }
        }
    }
}