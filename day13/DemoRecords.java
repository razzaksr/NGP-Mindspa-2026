// immutable class
// record offers accessors(getter by propertyname itself), constructors, toString, hashCode, equals, by default

record Vehicle(String regno, String manu, int cc, double cost){}
public class DemoRecords{
	public static void main(String[] arr){
		Vehicle v1 = new Vehicle("tn54w1234","Suzuki",1200,75600.45);
		System.out.println(v1);
		Vehicle v2 = new Vehicle("tn54ae8123","TVS",120,121000.5);
		System.out.println(v2.cc()); // getter
		System.out.println(v2.cost()); // getter
	}
}