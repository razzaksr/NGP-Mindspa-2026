import java.util.Scanner;
class ParseDemo{
	public static void main(String[] make){
		String cardLimit = "1444.6";int required=0;
		double limit =  Double.parseDouble(cardLimit);
		Scanner scan = new Scanner(System.in);
		System.out.println("Tell us amount to debit");
		required = scan.nextInt();
		if(limit>=required) {
			limit-=required;
			System.out.println(required+" debited");
		}
		else System.out.println("Insufficient balance");
	}
}