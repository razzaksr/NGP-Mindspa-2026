import java.util.Scanner;
import java.util.TreeSet;
class CRUD{
    static final int READ = 0;
    static final int CREATE=1;
    static final int UPDATE=2; 
    static final int DELETE=3;
    int permission=-1;
    TreeSet<String> frequentApps = new TreeSet<>((a1,a2)->a2.compareTo(a1));
    
    public CRUD(){
        frequentApps.add("irctc");frequentApps.add("mera ration");frequentApps.add("parivahaan");
    }
    public CRUD(int role){
        frequentApps.add("irctc");frequentApps.add("mera ration");frequentApps.add("parivahaan");
        permission=role;
    }
    public void upload(String app)// create
    {
        if(permission==CREATE){
            frequentApps.add(app);
            System.out.println(app+" uploaded successfully");
        }else System.out.println("403 Unauthorized access");
    }
    public void viewApps(){
        if(permission==CREATE||permission==READ)
            frequentApps.stream().forEach(each->System.out.println(each));
        else System.out.println("403 Unauthorized access");
    }
    public void modify(String exists, String alter){
        if(permission==UPDATE){
            if(frequentApps.contains(exists)){
                frequentApps.remove(exists);
                frequentApps.add(alter);
                System.out.println(exists+" replaced by "+alter);
            }else System.out.println(exists+" not available");
        }else System.out.println("403 Unauthorized access");
    }
    public void delete(String exists){
        if(permission==DELETE){
            if(frequentApps.contains(exists)){
                frequentApps.remove(exists);
                System.out.println(exists+" removed from uploaded list");
            }else System.out.println(exists+" not available");
        }else System.out.println("403 Unauthorized access");
    }
}
public class RbacCrud
{
	public static void main(String[] args) {
	    Scanner scan = new Scanner(System.in);
	    CRUD crud = new CRUD(2);
	    crud.upload("Ayushman");
	    crud.viewApps();
		scan.close();
	}
}