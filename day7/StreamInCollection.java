import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
class StreamInCollection{
	public static void main(String[] ar){
		List<Integer> list = new LinkedList();
		list.add(12);list.add(92);
		list.add(88);list.add(21);
		list.add(15);list.add(91);
		list=list.stream().map(data->data/=2).collect(Collectors.toList());
		System.out.println(list);
		list = list.stream().filter(data->data%2==0).collect(Collectors.toList());
		System.out.println(list);
	}
}