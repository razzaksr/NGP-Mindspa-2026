package day10;
import java.util.Arrays;
import day10.Finance.Bond;
class DemoInner{
	public static void main(String[] arr){
		Finance fin = new Finance();
		Bond b1 = fin.new Bond();
		fin.update(12,18);
		System.out.println(b1);
	}
}
class Finance{
	class Bond{
		int[] duration={1,4,9,12,24};
		public String toString(){ return Arrays.toString(duration);}
	}
	public void update(int old, int newOne){
		Bond b2 = new Bond();
		for(int index=0;index<b2.duration.length;index++){
			if(b2.duration[index]==old) 
				b2.duration[index]=newOne;
		}
	}
}