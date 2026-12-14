import java.util.ArrayList;
import java.util.Collections;
class AP{
	String name;
	Integer exp;
	public String toString()
	{return name+" "+exp+"\n";};
}
class LambdaCollection{
	public static void main(String[] arr){
		AP ap1=new AP();
		ap1.name="Arunkumar";ap1.exp=8;
	AP ap2=new AP();
		ap2.name="Balaji";ap2.exp=15;
	AP ap3=new AP();
		ap3.name="Vinoth";ap3.exp=2;
		ArrayList<AP> staffList = new ArrayList<AP>();staffList.add(ap1);
		staffList.add(ap2);
		staffList.add(ap3);
		Collections.sort(staffList,(o1,o2)->o1.exp.compareTo(o2.exp));
		System.out.println(staffList);
	}
}