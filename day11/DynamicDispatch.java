import java.util.Collections;
class DynamicDispatch extends HandsOnLoading{
	public void traverse(){
		System.out.println("Traverse invoked for reverse order");
		int position = banks.size()-1;
		while(position>=0){
			System.out.println(banks.get(position));
			position--;
		}
	}
	// override
	public void fetch(){
		Collections.sort(banks,(b1,b2)->b1.length()-b2.length());
		System.out.println("Length based ascending order ");
		System.out.println(banks);
	}
	public static void main(String[] alpha){
		// reference type>> DynamicDispatch
		// Object type>> DynamicDispatch
		// DynamicDispatch ride = new DynamicDispatch();
		
		// reference> HandsOnLoading, object type HandsOnLoading
		//HandsOnLoading hands = new HandsOnLoading();

		// reference> DynamicDispatch, object type DynamicDispatch
		// DynamicDispatch hands = new DynamicDispatch();

		// reference>> HandsOnLoading, object type DyanmicDispatch
		HandsOnLoading hands = new DynamicDispatch();
		hands.fetch(); 
		// hands.traverse(); cannot be called even though memory from derived
		// reference>> HandsOnLoading object type>> Helper
		hands = new Helper();
		hands.fetch();
	}
}
class Helper extends HandsOnLoading{
	public void fetch(){
		System.out.println("Nothing to be fetched");
	}
}