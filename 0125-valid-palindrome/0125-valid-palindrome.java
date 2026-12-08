class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder(); 
        for (char c : s.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) continue;
            char toLower = Character.toLowerCase(c);
            sb.append(toLower);
        }

        StringBuilder sb2 = new StringBuilder();
        for (int i=s.length()-1; i>=0; i--) {
            char c = s.charAt(i);
            if (!Character.isLetterOrDigit(c)) continue;
            sb2.append(Character.toLowerCase(c));
        }

        if (sb.toString().equals(sb2.toString())) return true;
        return false;
    }
}