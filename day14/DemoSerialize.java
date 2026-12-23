import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
public class DemoSerialize{
	public static void main(String[] arr)throws IOException{
		Vehicle v1=new Vehicle();v1.regno="tn54w1234";v1.cc=1200;
		Vehicle v2=new Vehicle();v2.regno="tn43r5712";v2.cc=1500;
		List<Vehicle> myList = List.of(v1,v2);
		File myFile = new File("vehicle.dat");
		FileOutputStream fos = new FileOutputStream(myFile);
		ObjectOutputStream oos = new ObjectOutputStream(fos);// encode
		oos.writeObject(myList); //oos.writeObject(v2);// only one object
		oos.close();
		fos.close();
	}
}

class Vehicle implements Serializable{
	String regno;
	int cc;
}