import java.util.Scanner;
class ControlDemo{
	public static void main(String[] exp){
		Scanner scan = new Scanner(System.in);
		String role = "fde";double ctc=0;
		System.out.println("Tell us desired role ");
		role = scan.next();
		/*
		double ctc = switch(role){
			case "fde","FDE","cloud"->4.5;
			case "sde","SDE","sdet"->2.5;
			case "ai","AI"->7.8;
			default->1.9;
		};
		*/
		//if(role=="fde")// only if String is literal
		if(role.equalsIgnoreCase("fde")||role.equalsIgnoreCase("cloud"))
			ctc = 4.5;
		else if(role.compareToIgnoreCase("sde")==0||role.compareToIgnoreCase("sdet")==0)
			ctc = 2.5;
		else if(role.equalsIgnoreCase("ai"))
			ctc = 7.8;
		else ctc=1.9;
		System.out.println(role+" get "+ctc);
	}
}