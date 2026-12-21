public class DemoAbstract extends Features{
	// override
	void meetings(){System.out.println("Meetings organized by Placement Cell");}
	public static void main(String[] arr){
		DemoAbstract feat = new DemoAbstract();
		feat.assign(); feat.meetings();
	}
}
// partial abstraction
abstract class Features{
	public Features(){System.out.println("Features Constructor");}
	// abstract need to be overriden at derived class
	abstract void meetings();
	// non abstract >> concreate method
	void assign(){System.out.println("Host will assign roles");}
}