import java.util.Scanner;
import java.util.Arrays;
class Migrate{
	public static int[] swap(int[] nums){
		nums[0] *= nums[1];
		nums[1] = nums[0] / nums[1];
		nums[0] /= nums[1];
		return nums;
		//return new int[]{nums[1],nums[0]};
	}
	public static void main(String[] victor){
		Scanner ngp=new Scanner(System.in);
		int[] nums = new int[2];
		System.out.println("Enter the data ");
		nums[0] = ngp.nextInt();
		nums[1] = ngp.nextInt();	
		System.out.println(Arrays.toString(nums));
		System.out.println(Arrays.toString(swap(nums)));

	}
}