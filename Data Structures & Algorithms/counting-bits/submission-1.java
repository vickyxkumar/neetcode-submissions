class Solution {
    public int[] countBits(int n) {
        int [] history = new int[n+1];
        history[0] = 0;
        if(n == 0) return history;
        history[1] = 1;
        if(n == 1) return history;
        int i = 1;
        while(i*2 <= n){
            int end = i * 2;
            for(int j = 0; j< end; j++){
                if(j+end > n) break;
                history[j+end] = history[j] + 1;
            }
            i = end;
        }

        return history;


    }
}
