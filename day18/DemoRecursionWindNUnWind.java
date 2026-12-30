public class DemoRecursionWindNUnWind
{
    // before call recursion finding sum
    public static int findSum(int number,int sum){
        // base condition
        if(number==0) return sum;
        sum+=number;
        return findSum(number-1,sum);// recursive call
    }
    // after recursion returns finding sum
    public static int findSumByUnwind(int number){
        if(number!=0)
		return number+findSumByUnwind(number-1);// recursive call
        return 0;
    }
	public static void main(String[] args) {
		System.out.println(findSum(7,0));
		System.out.println(findSumByUnwind(7));
	}
}