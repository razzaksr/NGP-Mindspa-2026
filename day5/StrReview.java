import java.util.StringTokenizer;
class StrReview{
	public static void main(String[] str){
		String product = "iphone pro,price dropped;five percent";
		//product=product.toUpperCase();// immutable
		StringTokenizer divide = new StringTokenizer(product," ,;");
		System.out.println(divide.countTokens());
		product="";
		while(divide.hasMoreTokens()){
			char[] temp = divide.nextToken().toCharArray();
			for(int index=0;index<temp.length;index++)
				temp[index]-=32;
			//product+=new String(temp)+" ";
			product=product.concat(new String(temp)+" ");
		}
		//product = new String(items);
		System.out.println(product);
	}
}