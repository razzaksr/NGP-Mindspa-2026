import java.util.Scanner;
class Patterns{
	public static void main(String[] pat){
		String username="";
		Scanner get = new Scanner(System.in);
		System.out.println("Tell us your name ");
		username = get.nextLine();
		int size = username.length();
		for(int row=0;row<size;row++){
			for(int ch=0;ch<size;ch++){
				System.out.print(username.charAt(ch));
			}
			System.out.println();
		}
	}
}