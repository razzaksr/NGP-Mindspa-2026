public class XorBitWise
{
	public static void main(String[] args) {
	    int delta = 20;
	    System.out.println(delta^delta);// self xor
	    // Xor with Zero
	    System.out.println(delta^0);// 20>> 10100, 0>> 00000, ^ >> 10100>> 20
	    
	    // Xor with 1>> odd - 1, even+1
	    // 45>> 101101, 1>> 000001, ^ >> 101100 >> 44
	    System.out.println(delta^1);// 20>>10100, 1>> 00001, ^ >> 10101 >> 21
	    System.out.println(92^1);
	    System.out.println(45^1);
	    System.out.println(67^1);
	    
	    // 01111>> 15
	    // 10100>> 20
	    // 11011>> ^ >> 27
	    // 01000>>  8 
	    // 10011>> 19
	    System.out.println(15^delta^8);
	    
	    // Xor Cancellation
	    // 01111>> 15
	    // 10100>> 20
	    // 11011>> ^ >> 27
	    // 01111>> 15
	    // 10100>> 20
	    System.out.println(15^delta^15);
	}
}