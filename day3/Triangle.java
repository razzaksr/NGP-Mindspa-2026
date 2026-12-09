import java.util.Scanner;
class Triangle{
	public static void main(String[] pat){
		String username="";
		Scanner get = new Scanner(System.in);
		System.out.println("Tell us your name ");
		username = get.nextLine();
		int size = username.length();
		for(int row=0;row<size;row++){
			for(int sp=size;sp>row;sp--)
				System.out.print(" ");
			for(int ch=0;ch<=row;ch++)
		System.out.print(username.charAt(ch));
			System.out.println();
		}
	}
}