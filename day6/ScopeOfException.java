import java.util.Scanner;
class ScopeOfException{
	public static void main(String[] arr){
		int dist = 0,speed = 0;double estimated=0;
		Scanner scan = new Scanner(System.in);
		try{
			System.out.println("Choose  distance to travel ");
		dist = scan.nextInt();
		System.out.println("Choose speed ");
		speed = scan.nextInt();
		estimated = dist/speed;

		}catch(ArithmeticException hi){
			System.out.println(hi.getMessage());
			System.out.println("Speed must be non zero number ");
			speed = scan.nextInt();
			estimated = dist/speed;
		}
	System.out.println("ETA: "+estimated);
	}
}