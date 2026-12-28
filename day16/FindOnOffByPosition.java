import java.util.Scanner;
public class FindOnOffByPosition
{
	public static void main(String[] args) {
	    int delta = 0, pos=0; 
	    Scanner scanner = new Scanner(System.in);
	    System.out.println("enter the number following with position ");
	    delta = scanner.nextInt();
	    pos = scanner.nextInt();
	    System.out.println((delta&(1<<pos))!=0);
	    scanner.close();
	}
}