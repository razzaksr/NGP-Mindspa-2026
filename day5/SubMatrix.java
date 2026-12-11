import java.util.Arrays;
class SubMatrix{
	public static void offer(double[][] arr,int top, int bot, int left, int right){
		if(top>=0&&top<arr.length&&bot<=arr.length){
			for(int row=top;row<=bot;row++){
				for(int col=left;col<arr[row].length&&col<=right;col++){
					arr[row][col]-=(arr[row][col]*0.200);
				}
			}
		}
	}
	public static void main(String[] sub){
		double[][] costs = {
			{310.7,256.7,120.5},
			{900.5,560.7,54.5,85.3,76.4},
			{98.6,45.8},
			{92.6,73.9,210.6}
		};
		SubMatrix.offer(costs,1,3,1,2);
		for(double[] row:costs)System.out.println(Arrays.toString(row));
	}
}