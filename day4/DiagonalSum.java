class DiagonalSum{
	public int diagonalSum(int[][] mat){
		int size = mat.length, sum=0;
		for(int pos=0;pos<size;pos++){
			sum+=mat[pos][pos];// primary
			sum+=mat[pos][size-1-pos];// secondary
		}
		if(size%2!=0)	sum-= mat[size/2][size/2];
		return sum;
	}
	public static void main(String[] ngp){
		int[][] case1 = {
			{1,2,3,4,5},
			{5,4,3,2,1},
			{6,7,8,9,0},
			{0,9,8,7,6},
			{1,2,3,4,5}
		};
		int[][] case2 = {
			{1,1,1,1},{1,1,1,1},{1,1,1,1},{1,1,1,1}
		};
		DiagonalSum dia = new DiagonalSum();
		System.out.println(dia.diagonalSum(case1));
		System.out.println(dia.diagonalSum(case2));
	}
}