public class RemoveDuplicatesByParallelTP
{
    public static void main(String[] args) {
	    int[] arr = {1,1,2,2,3,3,4,4};
	    int start=0, end=start+1, size = arr.length;
	    while(end<size){
	        if(arr[start]!=arr[end]){
	            start++;
	            arr[start]=arr[end];
	        }
	        end++;
	    }
	    System.out.println(start+1);
	}
}