class Solution {
    public int countOrders(int n) {
        long dp[]=new long[501];
        int mod=(int)Math.pow(10,9)+7;
        dp[1]=1L;
        dp[2]=6L;
        for(int i=3;i<=n;i++){
            int odd=(2*i)-1;
            int per=odd*(odd+1)/2;
            dp[i]=(dp[i-1]*per)%mod;
        }
        return (int)dp[n];
    }
}
