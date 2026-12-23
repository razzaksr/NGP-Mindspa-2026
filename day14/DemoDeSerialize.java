import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
public class DemoDeSerialize{
	public static void main(String[] arr)throws IOException,ClassNotFoundException{
		File myFile = new File("vehicle.dat");// source
		FileInputStream fis = new FileInputStream(myFile);
		ObjectInputStream ois = new ObjectInputStream(fis);
		List<Vehicle> received = (List<Vehicle>) ois.readObject();
		for(Vehicle each:received) System.out.println(each.regno+" "+each.cc);
		ois.close();
		fis.close();
	}
}
