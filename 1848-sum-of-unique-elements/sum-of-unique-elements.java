class Solution {
    public int sumOfUnique(int[] nums) {
        int sum = 0;
        boolean a;
        for (int i = 0; i < nums.length - 1; i++) {
            a = false;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    nums[j] = 0;
                    a = true;
                }
            }
            if (a == true) {
                nums[i] = 0;
            }
        }
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
        }
        return sum;
    }
}