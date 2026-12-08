class SwapByBit{
	public static void main(String[] bits){
		char alpha = 'D', beta = 'A';
		alpha ^= beta;
		beta ^= alpha;
		alpha ^= beta;
		System.out.println(alpha+" "+beta);
	}
}