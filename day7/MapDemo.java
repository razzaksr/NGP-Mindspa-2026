import java.util.Map;
import java.util.HashMap;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.TreeMap;
import java.util.Collection;
import java.util.Set;
class MapDemo{
	public static void main(String[] ar){
		Map<String,Long> contact = new LinkedHashMap();
		contact.put("Razak",8765456755L);
		contact.put("Sabari",456787656784L);
		contact.put("Vinayak",9876545678L);
		contact.put("Richard",5676567845L);
		Map<String,Long> android = new TreeMap<String,Long>();
		android.putAll(contact);
		System.out.println(contact);
		System.out.println(android);
		contact.remove("Sabari");
		System.out.println(android.containsValue(456787656784L));
		System.out.println(contact.getOrDefault("SAbari",-1L));
		Collection<Long> number= android.values();
		System.out.println(number);
		Set<String> names = contact.keySet();
		System.out.println(names);
		for(Map.Entry<String, Long> each:android.entrySet()){
			System.out.println(each.getKey()+" -> "+each.getValue());
		}
	}
}