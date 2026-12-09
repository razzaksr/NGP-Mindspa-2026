import java.util.Scanner;
class Diamond{
	public static void main(String[] pat){
		String username="";
		Scanner get = new Scanner(System.in);
		System.out.println("Tell us your name ");
		username = get.nextLine();
		int size = username.length();
		size=(size/2)+1;
		for(int row=0;row<size;row++){
			for(int sp=size;sp>row;sp--)
				System.out.print(" ");
			for(int ch=0;ch<=row*2;ch++)
		System.out.print(username.charAt(ch));
			System.out.println();
		}
		for(int row=size-2;row>=0;row--){
			for(int sp=size;sp>row;sp--)
				System.out.print(" ");
			for(int ch=0;ch<=row*2;ch++)
		System.out.print(username.charAt(ch));
			System.out.println();
		}
	}
}