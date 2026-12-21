import java.util.Arrays;
public class DemoInstance{
	public static void main(String[] arr){
		SQL obj = new Files(); 
		// obj.read(); // read overriden from SQL 
		// obj.greet();// due to factory instance
		// check obj is having Files obj then file.greet
		if(obj instanceof Files file){
			file.greet(); file.read();
		}
	}
}
class SQL{
	public void read(){ System.out.println("Read from DB"); }
}
class Files extends SQL{
	int[] arr = {8,5,2,7,9,3,2};
	public void greet(){ System.out.println("Files as derived class"); }
	public void read(){
		System.out.println("REad from array");
		System.out.println(Arrays.toString(arr));
	}
}