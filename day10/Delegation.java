import java.util.Hashtable;
import java.util.Map;
class Delegation{
	public static void main(String[] arr){
		Scrum master = new Scrum();
		master.sdlc();
	}
}
class Scrum{
	public void sdlc(){
		class JIRA{
			Hashtable<String,String> board = new Hashtable<String,String>();
			public JIRA(){
				board.put("beneficiary module","victor");
				board.put("loans module","Prathap");
				board.put("credit card module","Razak");
			}
			public void find(String manager){
				for(Map.Entry<String,String> each:board.entrySet()){
					if(each.getValue().equals(manager)) {
						System.out.println(each.getKey());return;
					}
				}
				System.out.println("No project found for "+manager);
			}
		}
		JIRA kanban = new JIRA(); // delegated object
		kanban.find("richard");
		kanban.find("Prathap");
	}
}