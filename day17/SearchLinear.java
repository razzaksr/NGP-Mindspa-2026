public class SearchLinear
{
    public static int linear(int[] arr, int element){
        int size=arr.length;
        for(int index=0;index<size;index++){
            if(arr[index]==element) return index+1;
        }
        return -1;
    }
    public static void main(String[] args) {
	    int[] arr = {98,12,56,8,34,16,11,76};
	    System.out.println(linear(arr,56));
	}
}