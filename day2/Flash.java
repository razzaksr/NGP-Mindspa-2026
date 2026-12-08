import java.util.Scanner;
class Flash{
	public static void main(String[] sale){
		Scanner scan = new Scanner(System.in);
		int required = 0, sold=0, bills=0, stock=100; 
		double time = 12.01;
		while(stock>0&&time<=12.40){
			System.out.println("How much ps5 needed");
			required = scan.nextInt();
			if(required<=stock){
				sold+=required;
				bills++;
				stock-=required;
				System.out.println("Enjoy the gaming");
			}else System.out.println(stock+" is available");
			time+=0.01;
		}
		System.out.println("No of ps5 sold "+sold+" billed "+bills+"sale ended "+time);
	}
}