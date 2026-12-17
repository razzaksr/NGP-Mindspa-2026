import java.util.HashMap;
class DemoHierarchy{
	public static void main(String[] arr){
		IPL ipl = new IPL();// derived>> legacy
		Bcci bc = new Bcci();// derived>>legacy
		bc.suspend("mi");	
		ipl.modify();ipl.viewStats();
	}
}
class Warehouse{
	protected HashMap<String, Double> stats = new HashMap<String,Double>();
	public Warehouse(){
		stats.put("csk",2.0);stats.put("mi",0.1);stats.put("rcb",0.0);
	}
	public void viewStats(){System.out.println(stats);}
}
class Bcci extends Warehouse{
	public boolean suspend(String key){
		if(stats.containsKey(key)){
			stats.remove(key);return true;
		}else return false;
	}
}
class IPL extends Warehouse{
	public void modify(){
		if(stats.containsKey("mi")){
			stats.put("mi",stats.getOrDefault("mi",0.0)+1.1);
		}
	}
}