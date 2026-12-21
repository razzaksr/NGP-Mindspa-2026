import java.util.HashMap;
import java.util.Scanner;
public class Suzuki{
	public static void main(String[] arr){
		Scanner scan = new Scanner(System.in);
		System.out.println("Let us know model ");
		String car = scan.next();
		Offer offer = new ManufacturerOffer(); offer.discount(car);
		offer = new DealerOffer(); offer.discount(car);
	}
}
abstract class Offer{
	HashMap<String, Integer> models;
	public Offer(){
		models  = new HashMap();
		models.put("sigma",756000);models.put("delta",851000);models.put("zeta",910000);models.put("alpha",951000);
	}
	abstract void discount(String model);
}
class ManufacturerOffer extends Offer{
	public void discount(String users){
		double cost = switch(users){
			case "sigma","delta" -> models.get(users) - 10000;
			case "zeta","alpha" -> models.get(users) - 15000; default -> 0;
		};
		System.out.println(users+" "+cost);
	}
}
class DealerOffer extends Offer{
	public void discount(String users){
		double cost = switch(users){
			case "sigma","delta" -> models.get(users) -17000;
			case "zeta","alpha" -> models.get(users) - 20000; default -> 0;
		};
		System.out.println(users+" "+cost);
	}
}