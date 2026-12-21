// functional interface>> only one abstract methods>> lambda expression
interface Macros{
	double healthyFats(double each);
}
public class DemoFunMark implements Info{
	public static void main(String[] arr){
		Macros mac = (each) -> {return each*0.7;};
		System.out.println(mac.healthyFats(58.60));
	}
}
// marked interface>> Serializable, Cloneable
interface Info{}