class Guest{
	double[] wts={67,90,120,87,75,55,61};
}
interface Metrics{
	double protein(double each);
	double calories(double each);
}
// parent>> Metrics, Guest
public class HandsOnMultiple extends Guest implements Metrics{
	public double protein(double each){
		return each*1.8;
	}
	public double calories(double each){
		return each*24;
	}
	public static void main(String[] arr){
		HandsOnMultiple multi = new HandsOnMultiple();
		for(double wt:multi.wts){
			System.out.println(wt+" need calories of "+multi.calories(wt));
			System.out.println(wt+" need proteins of "+multi.protein(wt));
		}
	}
}