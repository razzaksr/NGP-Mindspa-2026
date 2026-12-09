import java.util.Arrays;
class Reverse{
	public static void main(String[] two){
		double[] ctc = {1.4,8.9,4.1,2.9,1.2};
		// bi directional reverse
		int start=0,end=ctc.length-1;
		while(start<end){
			ctc[start]*=ctc[end];
			ctc[end]=ctc[start]/ctc[end];
			ctc[start]/=ctc[end];
			start++;end--;
		}
		System.out.println(Arrays.toString(ctc));
	}
}