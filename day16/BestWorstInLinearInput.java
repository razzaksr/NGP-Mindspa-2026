public class BestWorstInLinearInput
{
    public static int seek(int[] numbers, int target){
        int cap = numbers.length;
        for(int index=0;index<cap;index++){
            if(numbers[index]==target) return index;
        }
        return -1;
    }
	public static void main(String[] args) {
	    // best >> 1
		System.out.println(seek(new int[]{12,45,78,33,1,8,3,12},12));
		// worst >> n
		System.out.println(seek(new int[]{45,78,33,1,8,3,12},12));
	}
}