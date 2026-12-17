package day10;
import java.util.Arrays;
import java.util.Comparator;
class DemoInnerLocal{
	public static void main(String[] arr){
		DemoInnerLocal local = new DemoInnerLocal();
		local.recall();
	}
	public void recall(){
		// locall inner
		class Minimalist{
			String[] products = {"face serums", "hair serums"};
			public void show(){
				System.out.println(Arrays.toString(products));
			}
		}
		// Minimalist min=new Minimalist();min.show();
		// anonymous inner
		// new Minimalist().show();
		Minimalist min=new Minimalist();
		Arrays.sort(min.products,new Comparator<String>(){
			public int compare(String o1,String o2){
				return o2.compareTo(o1);
			}
		});
		min.show();
	}
}