import java.util.Collections;
class HandsOnRiding extends HandsOnLoading{
	public void traverse(){
		System.out.println("Traverse invoked for reverse order");
		int position = banks.size()-1;
		while(position>=0){
			System.out.println(banks.get(position));
			position--;
		}
	}
	// override so parent's fetch will not invoke
	public void fetch(){
		Collections.sort(banks,(b1,b2)->b1.length()-b2.length());
		System.out.println("Length based ascending order ");
		System.out.println(banks);
	}
	public static void main(String[] alpha){
		HandsOnRiding ride = new HandsOnRiding();
		ride.traverse();
		ride.fetch();
	}
}