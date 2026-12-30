class CountGoodNumbers {
    // since base can be binary that is either choice of 5(0,2,4,6,8) or choice of 4(2,3,5,7) in 0-9 numbers
    static final long mod = 1_000_000_007;
    public int countGoodNumbers(long n) {
        long ePos = (n+1)/2;
        long oPos = n/2;
        long eWays = power(5,ePos);
        long oWays = power(4,oPos);
        return (int) ((eWays*oWays)%mod);
    }
    private long power(long base, long exp){
        long result=1;
        while(exp>0){
            if(exp%2==1)
                result=(result*base)%mod;
            base = (base*base)%mod;
            exp/=2;
        }
        return result;
    }
}