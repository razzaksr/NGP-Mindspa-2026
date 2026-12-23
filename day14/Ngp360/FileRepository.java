import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.List;
import java.util.ArrayList;
public class FileRepository{
	private final File myFile = new File("ngp-tpc.dat");
	public void save(List<Company> companies){
		try{
			FileOutputStream fos = new FileOutputStream(myFile);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(companies);
			oos.close();
			fos.close();
		}catch(IOException ioe){}
	}
	public List<Company> load(){
		try{
			FileInputStream fis = new FileInputStream(myFile);
			ObjectInputStream ois = new ObjectInputStream(fis);
			List<Company> fetched = (List<Company>)ois.readObject();
			ois.close();
			fis.close();
			return fetched;
		}catch(IOException | ClassNotFoundException e){}
		return new ArrayList<Company>(); // if there is no existing list in the file
	}
}