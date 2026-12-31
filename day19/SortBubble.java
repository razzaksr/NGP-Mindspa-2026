import java.util.Arrays;
public class SortBubble
{
    public static void bubble(int[] items){
        int size = items.length;
        for(int index=0;index<size-1;index++){
            for(int actual=0;actual<size-index-1;actual++){
                int comp=actual+1;
                if(items[actual]<items[comp]){
                    items[actual]^=items[comp];
                    items[comp]^=items[actual];
                    items[actual]^=items[comp];
                }
            }
        }
    }
	public static void main(String[] args) {
		int[] arr = {12, 67, 92, 7, 14, 21, 4};
		System.out.println(Arrays.toString(arr));
		bubble(arr);
		System.out.println(Arrays.toString(arr));
	}
}