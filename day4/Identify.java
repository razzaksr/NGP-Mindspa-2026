import java.util.Arrays;
class Identify{
	public void accept(String role){
		System.out.println("What requested "+role);
		role = switch(role){
			case "fde"->"forward deployed engineer";
			case "fsd"->"full stack developer";
			case "pmp"->"Poroject Management";
			default->"Software Developer";
		};
		System.out.println(role+" extended");
	}
	public void trace(String[] roles){
		int start=0,end=roles.length-1;
		while(start<end){
			String third = roles[start];
			roles[start] = roles[end];
			roles[end] =third;
			start++;end--;
		}
	}
	public static void main(String[] term){
		Identify id = new Identify();
		String myRole = "fde";
		id.accept(myRole);
		//System.out.println(myRole+"in main");
		String[] exists={"sdet","iot developer","automation engineer","business analyst","data engineer","ml engineer"};
		id.trace(exists);
		System.out.println(Arrays.toString(exists));
	}
}