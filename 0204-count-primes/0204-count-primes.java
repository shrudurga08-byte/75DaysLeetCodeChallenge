class Solution {
    public int countPrimes(int n) {

        boolean[] isPrime = new boolean[n]; // default: false (assume all are prime)

        for (int i = 2; i * i < n; i++) {
            if (isPrime[i]) {
                continue;
            }
            for (int j = i * i; j < n; j += i) {
                isPrime[j] = true; // mark multiples as not prime
            }
        }

        int count = 0;
        for (int i = 2; i < n; i++) {
            if (!isPrime[i]) {
                count++;
            }
        }
        return count;
    }
}