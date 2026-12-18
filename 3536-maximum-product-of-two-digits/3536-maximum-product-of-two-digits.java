class Solution {
    public int maxProduct(int n) {
        int highest = 0;
        int second_highest = 0;

        while (n > 0) {
            int digit = n % 10;

            if (digit > highest) {
                second_highest = highest;
                highest = digit;
            } else if (digit > second_highest) {
                second_highest = digit;
            }

            n /= 10; // Remove the last digit
        }

        return highest * second_highest;
    }
}
