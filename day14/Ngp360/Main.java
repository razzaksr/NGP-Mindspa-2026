import java.time.LocalDate;
import java.util.Scanner;
public class Main{
	public static void main(String[] arr){
		CompanyService service = new CompanyService();
		Scanner scan =new Scanner(System.in);
		int choice = 0;
		do{
			System.out.println("Welcome to NGP Placemnet Cell");
			System.out.println("1. Schedule\n2. View\n3.Update the count\n4.Cancel\nAny for logout");
			choice = scan.nextInt(); int id=0;
			switch(choice){
				case 1: System.out.println("Enter id, name, role, date(yyyy-mm-dd) ");
						id = scan.nextInt(); 
						scan.nextLine();
						String name = scan.nextLine();
						String role = scan.nextLine();
						LocalDate date = LocalDate.parse(scan.next());
						Company com = new Company(id,name,date,role);
						service.schedule(com);
						break;
				case 2: service.view();break;
				case 3: System.out.println("Enter company id and count ");
						id = scan.nextInt();
						int count = scan.nextInt();
						service.update(id,count);
						break;
				case 4: System.out.println("Enter company id to cancel");
						id = scan.nextInt();
						service.cancel(id);
						break;
				default: System.out.println("Logging out, Thanks for using NGP 360");
						return;
			}
		}while(true);
	}
}