class Solution {
    public boolean checkTwoChessboards(String coordinate1, String coordinate2) {
        if (coordinate1.charAt(0) % 2 == coordinate2.charAt(0) % 2 && coordinate1.charAt(1) % 2 == coordinate2.charAt(1) % 2) return true;
        if (coordinate1.charAt(0) % 2 != coordinate2.charAt(0) % 2 && coordinate1.charAt(1) % 2 != coordinate2.charAt(1) % 2) return true;
        return false;
    }
}