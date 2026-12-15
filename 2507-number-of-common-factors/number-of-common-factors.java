class Solution {
    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public int commonFactors(int a, int b) {
        int n = gcd(a, b);
        int r = 0;
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                if (n / i == i) r++;
                else r += 2;
            }
        }
        return r;
    }
}