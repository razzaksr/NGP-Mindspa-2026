import java.util.Arrays;
public class SortQuick
{
    public static int findPiPoint(String[] arr, int start, int end){
        String piData = arr[end];
        int init = start-1;
        for(int index=start;index<end;index++){
            if(arr[index].compareTo(piData)>0){
                init++;
                String temp = arr[index];
                arr[index]=arr[init];
                arr[init]=temp;
            }
        }
        String temp = arr[end];
        arr[end]=arr[init+1];
        arr[init+1]=temp;
        return init+1;
    }
    public static void quick(String[] arr, int start, int end){
        if(start<end){
            int piPoint = findPiPoint(arr,start,end);
            quick(arr,start,piPoint-1);
            quick(arr,piPoint+1,end);
        }
    }
	public static void main(String[] args) {
		String[] arr = {"cts","accenture","zoho","microsoft","capegemini","tieto","deloitte"};
		quick(arr,0,arr.length-1);
		System.out.println(Arrays.toString(arr));
	}
}