class Solution {
    public int countValidStrings(int n, int k) {
        int MOD=1_000_000_007;
        int free=Math.min(n,k);
        int restricted=Math.max(0,n-k);
        long ans=(power(26,free,MOD)*power(25,restricted,MOD)) % MOD;
        return (int) ans;
    }


    private long power (long base , int exp, int mod)
    {
        long res=1;
     while(exp>0){
         if(exp%2==1){
             res=(res*base) % mod;
             
         }

         base=(base*base)%mod;
         exp/=2;
     }
        return res;
    }}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna