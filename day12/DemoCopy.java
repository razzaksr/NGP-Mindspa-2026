public class DemoCopy{
	public static void main(String[] arr)throws CloneNotSupportedException{
		Patient p1 = new Patient();p1.name="Victor";p1.cause="skin allergy";
		Patient p2 = p1;
		p2.name="Richard";
		System.out.println(p2.cause+" "+p2.name);
		System.out.println(p1.cause+" "+p1.name);
		Patient p3 = p1.clone();
		p3.cause = "cogh"; p3.name="Sabari";
		System.out.println(p3.name+" "+p3.cause);
		System.out.println(p1.cause+" "+p1.name);
	}
}
class Patient implements Cloneable{
	String name, cause;
	// overriden from Object class's clone
	public Patient clone()throws CloneNotSupportedException{
		return (Patient) super.clone();
	}
}