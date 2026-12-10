class Merging{
	public static void merge(int[] arr1, int m, int[] arr2, int n){
		int t1=m-1, t2=n-1, mg=m+n-1;
		while(t2>=0){
			if(t1>=0&&arr1[t1]>arr2[t2]){
				arr1[mg]=arr1[t1];
				t1--;
			}
			else {arr1[mg]=arr2[t2];t2--;}
			mg--;
		}
	}
	public static void main(String[] ar){

	}
}