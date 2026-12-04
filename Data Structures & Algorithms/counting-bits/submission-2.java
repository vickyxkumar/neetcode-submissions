class Solution {

    public int ones(int n) {
        int r = 0;
        while (n > 0) {
            if (n % 2 == 1) r++;
            n = n >> 1;
        }
        return r;
    }

    public int[] countBits(int n) {
        int[] res = new int[n + 1];
        for (int i = 0; i < res.length; i++) {
            res[i] = ones(i);
        }
        return res;
    }
}
