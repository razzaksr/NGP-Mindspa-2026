import java.util.Scanner;
class Slab{
	public static void main(String[] infy){
		double income = 0, tax=0;
		Scanner scan = new Scanner(System.in);
		System.out.println("Tell us the annual income");
		income=scan.nextDouble();
		tax  = (income>12.0&&income<=15.0)?5:(income>15.0&&income<=20.0)?10:(income>20.0&&income<=30)?25:(income>30)?30:0;
		System.out.println(income+" has to pay "+tax);
	}
}