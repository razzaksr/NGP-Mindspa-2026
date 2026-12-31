// inversion count
public class CountOfInversion
{
    public static int merge(int[] arr, int start, int mid, int end){
        int count=0;
        int[] tmp = new int[end-start+1];
        int left=start, right=mid+1, index=0;
        while(left<=mid&&right<=end){
            if(arr[left]<=arr[right]){
                tmp[index] = arr[left];
                left++;index++;
            }
            else{
                tmp[index]=arr[right];right++;index++;
                count += mid-left+1;
            }
        }
        while(left<=mid) {tmp[index]=arr[left];left++;index++;}
        while(right<=end) {tmp[index]=arr[right];right++;index++;}
        for(index=0;index<tmp.length;index++) 
            { arr[start+index] = tmp[index];}
        return count;
    }
    public static int inverseCount(int[] arr, int start, int end){
        if(start>=end) return 0;
        int mid = start+(end-start)/2;
        int count=0;
        count+=inverseCount(arr,start,mid);
        count+=inverseCount(arr,mid+1,end);
        count+=merge(arr,start,mid,end);
        return count;
    }
	public static void main(String[] args) {
		int[] arr = {4,3,2,1};
		System.out.println(inverseCount(arr,0,arr.length-1));
	}
}