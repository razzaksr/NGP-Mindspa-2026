import java.util.Scanner;
import java.util.Arrays;
class PrimeSieves{
	public static void main(String[] term){
		Scanner ngp = new Scanner(System.in);
		int limit = ngp.nextInt();
		boolean[] sieves = new boolean[limit+1];
		//Arrays.fill(sieves,true);
		for(int index=0;index<=limit;index++)
			sieves[index]=true;
		sieves[0]=false;sieves[1]=false;
		for(int index=2;index*index<=limit;index++){
			if(sieves[index]){
				for(int jack=index*index;jack<=limit;jack+=index) sieves[jack]=false;
			}
		}
		int count=0;
		for(int index=2;index<=limit;index++){
			if(sieves[index]) count++;
		}
		System.out.println(count);
	}	
}