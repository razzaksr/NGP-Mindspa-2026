import java.util.List;
import java.util.ArrayList;
class HandsOnLoading{
	List<String> banks;
	{
		// immutable list can't modify
		// banks=List.of("indian","karuru vysya","indian overseas","canara","hdfc","rbl","idfc","axis","union");
		// mutable list can be modified
		banks = new ArrayList<String>();
		banks.addAll(List.of("indian","karuru vysya","indian overseas","canara","hdfc","rbl","idfc","axis","union"));
	}
	// method with no param
	public void fetch(){
		banks.stream().forEach(each->System.out.println(each));
	}
	// overloaded with 1 param
	public void fetch(int index){
		if(index>=0&&index<banks.size()) System.out.println(banks.get(index));
		else System.out.println("Invalid "+index);
	}
	// overloaded with 1 param different type
	public void fetch(String obj){
		if(banks.contains(obj))
			System.out.println(obj+" positioned "+banks.indexOf(obj));
		else System.out.println(obj+" not exists");
	}
	// overloaded with 2 param
	public void fetch(int index, String phrase){
		System.out.println("Finding banks start with "+index+" and "+phrase);
		if(index>=0&&index<banks.size())
			banks.stream().filter(bank->bank.startsWith(phrase)).forEach(each->System.out.println(each));
		else System.out.println("Invalid "+index);
	}
	// overloaded with 2 param
	public void fetch(String phrase, int index){
		System.out.println("Finding banks end with "+index+" and "+phrase);
		if(index>=0&&index<banks.size())
			banks.stream().filter(bank->bank.endsWith(phrase)).forEach(each->System.out.println(each));
		else System.out.println("Invalid "+index);		
	}
	public static void main(String[] arr){
		// exact match resolution rule
		HandsOnLoading load = new HandsOnLoading();
		load.fetch();
		load.fetch(6);
		load.fetch(0,"indian");
	}
}