import java.util.Arrays;
class SortColors{
	public void sortColors(int[] arr) {
        int t1=0, act=0, t2=arr.length-1;
        while(act<=t2){
            if(arr[act]==2){
                int temp = arr[act];
                arr[act]=arr[t2];
                arr[t2]=temp;
                t2--;
            }
            else if(arr[act]==0){
                int temp = arr[act];
                arr[act]=arr[t1];
                arr[t1]=temp;
                t1++;act++;
            }else act++;
        }
    }
	public static void main(String[] ar){
		int[] arr={2,0,1};
		SortColors col = new SortColors();
		col.sortColors(arr);
		System.out.println(Arrays.toString(arr));
	}
}