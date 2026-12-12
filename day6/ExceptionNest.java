import java.util.Scanner;
import java.util.InputMismatchException;
class ExceptionNest{
	public static void main(String[] arr){
		int dist = 0,speed = 0;double estimated=0;
		Scanner scan = new Scanner(System.in);
		try{
			System.out.println("Choose  distance to travel ");
		dist = scan.nextInt();
		System.out.println("Choose speed ");
		speed = scan.nextInt();
		estimated = dist/speed;
		}catch(InputMismatchException hi){
			System.out.println(hi.getMessage());
			Scanner newScan = new Scanner(System.in);
			try{
				System.out.println("Distance and speed must be number ");
			dist = newScan.nextInt();
			speed = newScan.nextInt();
			estimated = dist/speed;
			}catch(ArithmeticException ae){
				System.out.println(ae);
				System.out.println("Speed must be non zero number ");
			speed = newScan.nextInt();
			}
			estimated = dist/speed;
		}
		catch(ArithmeticException am){
			am.printStackTrace();
			System.out.println("Speed must be non zero number ");
			speed = scan.nextInt();
			estimated = dist/speed;
		}
		catch(Exception parent){
			System.out.println(parent.getMessage());
		}
	System.out.println("ETA: "+estimated);
	}
}