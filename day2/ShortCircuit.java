import java.util.Scanner;
class ShortCircuit{
	public static void main(String[] event){
		int age = 0; String classify="";
		Scanner scan = new Scanner(System.in);
// OR Short circuit
		System.out.println("Tell us your weight classification");
		classify = scan.nextLine();
		System.out.println(classify);
		int slot = (classify.equalsIgnoreCase("light weight")||classify.equalsIgnoreCase("feather weight"))?9:(classify.equalsIgnoreCase("Heavyweight"))?12:15;
		System.out.println(slot);
		System.out.println("Tell us age ");
		age = scan.nextInt();
		String status = (age>=18&&age<=40)?"eligible":"Dont make trouble to us";
		System.out.println(status);
	}
}