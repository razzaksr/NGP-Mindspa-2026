import java.time.LocalDate;
import java.io.Serializable;
public class Company implements Serializable{
	int visitId=1;
	String name;
	LocalDate visitDate;
	int recruited;
	String role;
	public Company(){}
	public Company(int id,String name,LocalDate visited,String role){
		this.visitId=id;this.name = name;this.visitDate=visited;this.role=role;
	}
	public String toString(){return visitId+" "+name+" "+visitDate+" "+recruited+" "+role+"\n";}
}