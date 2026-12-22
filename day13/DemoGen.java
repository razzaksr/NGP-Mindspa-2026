import java.util.Arrays;
class Base <T> {
	private T[] arr;// can't create using new 
	public Base(T[] temp)  
		{ this.arr = temp; }
	public T[] trim(int start,int end)
		{ return Arrays.copyOfRange(arr,start,end); }
}
public class DemoGen{
	public static void main(String[] rr){
		Base<Integer> base = new Base<Integer>(new Integer[] {7,8,22,5,8,10});
		System.out.println(Arrays.toString(base.trim(1,4)));
		Base<String> base1 = new Base<String>(new String[]{"leet","geek","hacker","chef"});
		System.out.println(Arrays.toString(base1.trim(0,3)));
		Base base2 = new Base(new Object[]{"leet",false,2.3,'R'});
		System.out.println(Arrays.toString(base2.trim(0,3)));
	}
}