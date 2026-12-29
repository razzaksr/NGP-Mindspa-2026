public class SearchTernary
{
    public static int ternary(int[] arr, int element){
        int start=0, end=arr.length-1, mid1=-1, mid2=-1;
        while(start<=end){
            mid1=start+(end-start)/3;
            mid2=end-(end-start)/3;
            if(arr[mid1]==element) return mid1;
            if(arr[mid2]==element) return mid2;
            // lower bound
            if(element<arr[mid1]) end = mid1-1;
            // upper bound
            else if(element>arr[mid2]) start = mid2+1;
            // middle bound
            else {start=mid1+1;end=mid2-1;}
        }
        return -1;
    }
    public static void main(String[] args) {
	    int[] arr = {100,120,170,210,405,608,712};
	    System.out.println(ternary(arr,170));
	    System.out.println(ternary(arr,120));
	    System.out.println(ternary(arr,608));
	    System.out.println(ternary(arr,210));
	}
}