public class ClimbViaRecursion
{
    public static int climbStairs(int stairs) {
        if(stairs==1) return 1;
        if(stairs==2) return 2;
        return climbStairs(stairs-1)+climbStairs(stairs-2);
    }
    public static void main(String[] args) {
		System.out.println(climbStairs(45));
	}
}