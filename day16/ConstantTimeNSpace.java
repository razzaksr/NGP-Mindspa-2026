import java.util.Scanner;

public class ConstantTimeNSpace
{
	public static void main(String[] args) {
		String[] products = {"irctc","income efiling","passport seva","ayushman","parivahaan"};
		int index = -1; // O(1) space complexity
		Scanner ngp = new Scanner(System.in);
		System.out.println("Let us know which apps you require ");
		index = ngp.nextInt();
		if(index>=0&&index<products.length-1)
		    System.out.println("Requested app is "+products[index]);// O(1) time complexity
		else System.out.println("Invalid index");
		ngp.close();
	}
}