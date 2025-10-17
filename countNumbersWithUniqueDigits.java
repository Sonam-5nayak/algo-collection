class Solution {
    public int countNumbersWithUniqueDigits(int n) {
         int count = 1;
        if (n >= 1) {
            count += 9;
        }
        int base = 9;
        int remainingDigits = 9;
        for (int i = 2; i <= n; i++) {
            base *= remainingDigits;
            count += base;
            remainingDigits--;
        }
        return count;
    }
}
