import java.util.Scanner;
class Transactions{
	public static void main(String[] fee){
		Scanner get =  new Scanner(System.in);
		for(int per=1;per<=3;per++){
			int current = 0, prev=0, count=0;
			for(int tr=1;tr<=10;tr++){
				System.out.println("enter current balance ");
				current=get.nextInt();
				if(current<prev) count++;
				prev=current;// for next 
			}
			count-=3;
			if(count>0){
				System.out.println("Charges "+(count*20));
			}
		}
	}
}