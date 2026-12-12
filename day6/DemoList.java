import java.util.List;
import java.util.ArrayList;
import java.util.Iterator;
// List>> add, add(pos),get,remove,indexOf,iterator
class DemoList{
	public static void main(String[] arr){
		// Non generic
		List listOne = new ArrayList();
		ArrayList listTwo=new ArrayList();
		List listThree = List.of(12,4.5,"Razak");
		// generic
		ArrayList<Double> listFour = new ArrayList<Double>();
		listFour.add(9.2);listFour.add(12.5);listFour.add(4.5);
		listFour.add(9.2);listFour.add(1,1.5);listFour.add(3.1);
		//System.out.println(listFour);
		//for(int index=0;index<listFour.size();index++){
		//	System.out.println(listFour.get(index));
		//}
		Iterator<Double> it = listFour.iterator();
		while(it.hasNext()){
			double db = it.next();
			if(db==4.5) 
				//listFour.remove(db);// fail fast 
				it.remove();
		}
		System.out.println(listFour);
		System.out.println(listFour.indexOf(3.1));
		System.out.println(listFour.indexOf(4.5));
	}
}