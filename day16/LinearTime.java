public class LinearTime
{
	public static void main(String[] args) {
		String[] products = {"irctc","income efiling","passport seva","ayushman","parivahaan"};
		int cap = products.length;
		// O(1)>> space complexity
		// O(n)>> time complexity
		for(int index=0;index<cap;index++){
		    System.out.println(switch(products[index]){
		        case "irctc"->"Ministry of Railway App";
		        case "income efiling"->"Ministry of Finance";
		        case "passport seva"->"Ministry of Foriegn Affairs";
		        case "ayushman"->"Ministry of Health";
		        case "parivahaan"->"Ministry of Transport";
		        default->"Ministry of Water managament";
		    });
		}
	}
}