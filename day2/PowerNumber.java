class PowerNumber {
	public double myPow(double x, int n) {
		long power = Math.abs((long) n);
	        double result = 1.0;
        	while (power > 0) {
	            if ((power & 1) == 1) {
        	        result *= x;
	            }
        	    x *= x;
	            power >>= 1;
        	}
        	return n < 0 ? 1.0 / result : result;
    	}
	public static void main(String[] ngp){
		double res=new PowerNumber().myPow(2,5);
		System.out.pritnln(res);
	}
}