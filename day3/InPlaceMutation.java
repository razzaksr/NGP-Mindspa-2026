class InPlaceMutation{
	public static void main(String[] arr){
		int[] data = {1,2,3,4,5,6,7};
		int actual=0, trav=0, size=arr.length, user=5;
		while(trav<size){
			if(arr[trav]!=user){
				arr[actual]=arr[trav];
actual++;
			}
			trav++;
		}
	}
}