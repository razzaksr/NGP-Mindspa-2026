import java.util.Arrays;
class Transpose{
	public int[][] transpose(int[][] matrix){
		int rSize=matrix.length, cSize=matrix[0].length;
		int[][] newOne = new int[cSize][rSize];
		for(int row=0;row<rSize;row++){
			for(int col=0;col<cSize;col++){
				newOne[col][row]=matrix[row][col];
			}
		}
		return newOne;
	}
	public static void main(String[] ngp){
		Transpose pose = new Transpose();
		int[][] case1={{1,2,3},{4,5,6},{7,8,9}};
		int[][] case2={{1,2,3},{4,5,6}};
		int[][] result=pose.transpose(case2);
		for(int[] row:result) 
			System.out.println(Arrays.toString(row));
	}
}