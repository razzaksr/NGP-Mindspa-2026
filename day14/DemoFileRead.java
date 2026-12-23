import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
public class DemoFileRead{
	public static void main(String[] arr)throws IOException{
		//File myFile = new File("C:/Users/ADMIN/Downloads/ngp daily assessment 21122026.xml");
		File myFile = new File("Cassandra.doc");
		FileInputStream fis = new FileInputStream(myFile);
		int size = fis.available();// available bytes
		byte[] temp = new byte[size];
		fis.read(temp);
		System.out.println(new String(temp));
		fis.close();
	}
}