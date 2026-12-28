import java.util.Scanner;
public class Set1ByPosInBinary
{
	public static void main(String[] args) {
	    Scanner scan = new Scanner(System.in);
		int alpha = 0, pos=0;
		System.out.println("Let us know number and position to set 1's ");
		alpha = scan.nextInt();
		pos = scan.nextInt();
		System.out.println(alpha|(1<<pos));
		scan.close();
	}
}