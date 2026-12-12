import java.util.HashSet;
import java.util.TreeSet;
import java.util.LinkedHashSet;
class DemoSet{
	public static void main(String[] arr){
		LinkedHashSet<Integer>  setOne=new LinkedHashSet();
		setOne.add(45);setOne.add(12);setOne.add(98);
		setOne.add(92);setOne.add(45);setOne.add(26);
		HashSet<Integer> setTwo = new HashSet();
		TreeSet<Integer> setThree = new TreeSet();
		setTwo.addAll(setOne);setThree.addAll(setOne);
		setOne.remove(12);setThree.remove(45);;
		setTwo.remove(92);;setOne.add(11);
		System.out.println("Link "+setOne);
		System.out.println("Hash "+setTwo);
		System.out.println("Tree "+setThree);
		setOne.retainAll(setTwo);
		setTwo.removeAll(setThree);
		System.out.println("Link "+setOne);
		System.out.println("Hash "+setTwo);
		System.out.println("Tree "+setThree);
	}
}