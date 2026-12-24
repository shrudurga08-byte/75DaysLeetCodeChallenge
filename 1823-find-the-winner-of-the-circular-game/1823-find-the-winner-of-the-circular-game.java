class Solution {
    public int findTheWinner(int n, int k) {
        int winner = 0; // Base case: 0-based index for n = 1
        for (int i = 2; i <= n; i++) {
            winner = (winner + k) % i;
        }
        return winner + 1;
    }
}