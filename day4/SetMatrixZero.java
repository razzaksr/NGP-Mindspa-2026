class SetMatrixZero{
	public void setZeroes(int[][] matrix) {
        	int rSize=matrix.length, cSize=matrix[0].length;
	        boolean[] rowBool=new boolean[rSize];
        	boolean[] colBool=new boolean[cSize];
	        for(int row=0;row<rSize;row++){
        	    for(int col=0;col<cSize;col++){
                	if(matrix[row][col]==0){
                    	rowBool[row]=true;colBool[col]=true;
	                }
        	    }
        }
        for(int row=0;row<rSize;row++){
            for(int col=0;col<cSize;col++){
                if(rowBool[row]||colBool[col])
                    matrix[row][col]=0;
            }
        }
    }
}