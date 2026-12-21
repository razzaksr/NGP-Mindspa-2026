public class DemoTemplatePattern{
	public static void main(String[] arr){
		Store store = new L2R(); 
		store.traverse();
		store = new R2L(); 
		store.traverse();
	}
}
abstract class Store{ 
	int[] arr={1,2,3,4,5,6};
	abstract void traverse();
}
class L2R extends Store{
	public void traverse(){
		for(int each:arr){System.out.println(each);}
	}
}
class R2L extends Store{
	public void traverse(){
		for(int ind=arr.length-1;ind>=0;ind--) System.out.println(arr[ind]);
	}
}