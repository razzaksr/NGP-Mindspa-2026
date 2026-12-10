class Multi{
	public static void boundary(double[][] arr){
		int rSize = arr.length, cSize=arr[0].length;
		for(int col=0;col<cSize;col++)
			System.out.print(arr[0][col]+",");
		for(int row=1;row<rSize;row++)
			System.out.print(arr[row][cSize-1]+",");
		for(int col=cSize-2;col>=0;col--)
			System.out.print(arr[rSize-1][col]+",");
		for(int row=rSize-2;row>0;row--)
			System.out.print(arr[row][0]+",");
		System.out.println();
	}
	public static void rightToLeft(String[][] arr){
		for(int row=0;row<arr.length;row++){
			for(int col=arr[row].length-1;col>=0;col--){
				System.out.print(arr[row][col]+",");
			}
		}
	}
	public static void main(String[] ngp){
		double[][] bmis={
			{24.5,17.5,21.9,30.5},
			{31.9,20.5,21.5,35.6},
			{19.5,21.1,25.6,31.2}
		};
		// Multi.boundary(bmis);
		String[][] orgs = {
			{"cts","infy"},
			{"deloite","amazon","zoho"},
			{"flexcon"},
			{"capgemini","lti","wipro","tcs"}
		};
		Multi.rightToLeft(orgs);
	}
}