public class HandsOnRecursionTree
{
    public static int recursionTree(int number){
        if(number==1) return 1;
        if(number==0) return 0;
        // O(2^n)
        return recursionTree(number-1)+recursionTree(number-2);
    }
    public static void main(String[] args) {
		int result = recursionTree(5);
		System.out.println(result);
	}
}