// Single Bounded param
class Converter<T extends Number>{
	double perform(T data)
		{ return data.doubleValue()*data.doubleValue(); }
}
// Multiple bounded param
class Consider<T extends Number & Comparable<T>>{
	T data;
	public Consider(T value){data=value;}
	public int compareTo(T other)
		{ return this.data.compareTo(other); }
}
public class DemoBoundGen{
	public static void main(String[] arr){
		Converter<Float> con2 = new Converter<Float>();
		System.out.println(con2.perform(5.6f));
		Consider<Integer> con1 = new Consider<Integer>(56);
		System.out.println(con1.compareTo(89));
	}
}