import java.util.Scanner;
class HandsOnRegEx{
	public static void main(String[] arr){
		Scanner scan = new Scanner(System.in);
		String username="", email="",contact="",password="";Boolean status=true;
		/*System.out.println("Let us know your name ");
		username = scan.nextLine();	
		if(!username.matches("^[A-Za-z ]{4,20}$")){
			System.out.println("Invalid Username");
			status=false;
		}
		System.out.println("Let us know your email ");
		email=scan.next();
		if(!email.matches("^[A-Za-z0-9_]{2,}@[A-Za-z]{3,}+\\.[a-z]{2,20}$")){
			System.out.println("Invalid Email");
			status=false;
		}
		System.out.println("Let us know your contact no ");
		contact = scan.next();
		if(!contact.matches("[^A-Za-z ]{10}$")){
			System.out.println("Invalid Contact Number");
			status=false;
		}*/
		System.out.println("Choose the password ");
		password = scan.next();
		if(!password.matches("(?=.*[@#$!])(?=.+[0-9])[A-Za-z0-9@#$!]{8,12}$")){
			System.out.println("Invalid Password");
			status=false;
		}
		if(status)
			System.out.println(" Welcome "+username+ "to V-Commerce further updates will be sent to "+contact);
		else System.out.println("Try with proper details");
	}
}