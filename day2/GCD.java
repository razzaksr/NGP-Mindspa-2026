import java.util.Scanner;
class GCD{
	public static void main(String[] gc){
		int num1=0, num2=0;
		Scanner scan = new Scanner(System.in);;
		num1 = scan.nextInt();num2=scan.nextInt();
		// euclidean algorithm: 
		// gcd(num1,num2) => gcd(num2,num1%num2),...
		while(num2!=0){
			int temp = num2;
			num2 = num1%num2;
			num1=temp;
		}
		System.out.println(num1);;
		/*
		int minVal = Math.min(num1,num2);
		for(int step=minVal;step>=1;step--){
			if(num1%step==0&&num2%step==0) {
				System.out.println(step);break;
			}
		}
		*/
	}
}