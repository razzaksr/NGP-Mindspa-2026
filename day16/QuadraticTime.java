public class QuadraticTime
{
	public static void main(String[] args) {
		String[] items = {"cpu","ssd","mother board","exhaust fan","ram","gpu","keyboards","mouse","monitor","smbs"};
	    int cap = items.length;
	    // n
	    for(int index=0;index<cap;index++){
	        System.out.println("first buy "+items[index]);
	        System.out.println("next items ");
	        // n-1 >> n*n-1>> n2
	        for(int next=index+1;next<cap;next++){
	            if(index==next) continue;
	            System.out.print(items[next]+",");
	        }
	        System.out.println();
	    }
	}
}