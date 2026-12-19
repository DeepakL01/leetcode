class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i += 2) {
            sb.append(s.charAt(i));
            if (i + 1 < s.length()) {
                char shifted = (char) (s.charAt(i) + (s.charAt(i + 1) - '0'));
                sb.append(shifted);
            }
        }
        return sb.toString();
    }
}