import java.util.Arrays;
class LoadResolution{
	/*
	public static void alpha(int beta){	
		System.out.println(beta*=2);
	}
	*/
	/*
	public static void alpha(Integer beta){
		System.out.println(beta+2);
	}
	*/
	/*
	public static void alpha(double beta){
		System.out.println(beta/=2);
	}
	*/
	public static void alpha(int... beta){
		System.out.println("VarArgs invoked");
		Arrays.stream(beta).forEach(each->
			System.out.println(each)
		);
	}
	public static void main(String[] arr){
		//LoadResolution.alpha(12);// exact match int block
		// primitive widening rule:
		// byte -> short -> int -> long -> float -> double
		// char -> int -> float -> double
		// LoadResolution.alpha(12);// double has invoked due to widening
		// LoadResolution.alpha(12);// boxing rule>> int -> Integer
		LoadResolution.alpha(12);
		LoadResolution.alpha(88,89,22);
	}
}