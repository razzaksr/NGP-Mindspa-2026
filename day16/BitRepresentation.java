public class BitRepresentation
{
    public static void represent(int[] numbers){
        int cap = numbers.length;
        for(int index=0;index<cap;index++){
            System.out.println(Integer.toBinaryString(numbers[index]));
        }
    }
	public static void main(String[] args) {
	    // best >> 1
		represent(new int[]{12,45,78,33,1,8,3,12});
	}
}