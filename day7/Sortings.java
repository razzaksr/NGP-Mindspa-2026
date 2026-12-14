import java.util.ArrayList;
import java.util.Collections;
class Sortings{
	public static void main(String[] arr){
		ArrayList<Double> dbList = new ArrayList();
		dbList.add(1.2);dbList.add(5.6);
		dbList.add(6.2);dbList.add(18.5);
dbList.add(0.5);dbList.add(1.2);
		Collections.sort(dbList);
		Collections.reverse(dbList);
			Collections.replaceAll(dbList,1.2,0.5);
		System.out.println(dbList);
		System.out.println(Collections.max(dbList));
	System.out.println(Collections.min(dbList));
	}
}