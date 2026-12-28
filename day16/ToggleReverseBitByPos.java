import java.util.Scanner;
public class ToggleReverseBitByPos
{
	public static void main(String[] args) {
	    Scanner scan = new Scanner(System.in);
		int alpha = 0, pos=0;
		System.out.println("Let us know number and position reverse ");
		alpha = scan.nextInt();
		pos = scan.nextInt();
		System.out.println(alpha^(1<<pos));
		scan.close();
	}
}