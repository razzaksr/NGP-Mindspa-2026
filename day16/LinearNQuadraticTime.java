public class LinearNQuadraticTime
{
    // O(n2)
    public static void postfix(int[] numbers){
        int cap = numbers.length, postfixSum = 0;
        // n
        for(int index=0;index<cap;index++){
            System.out.println("Each Number "+numbers[index]);
        }
        // n2
        for(int index=0;index<cap;index++){
            postfixSum=0;
            for(int next=index+1;next<cap;next++){
                postfixSum+=numbers[next];
            }
            System.out.println(numbers[index]+" "+postfixSum);
        }
    }
	public static void main(String[] args) {
		postfix(new int[]{1,2,3,4,5});
	}
}