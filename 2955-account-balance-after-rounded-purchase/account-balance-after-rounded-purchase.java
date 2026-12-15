class Solution {
    public int accountBalanceAfterPurchase(int purchaseAmount) {
        int x = 100 - purchaseAmount;
        if (x % 10 <= 5) return x - x % 10;
        else return x - x % 10 + 10;
    }
}