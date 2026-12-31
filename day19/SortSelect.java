import java.util.Arrays;
public class SortSelect
{
    public static void selection(int[] items){
        int size = items.length;
        for(int select=0;select<size-1;select++){
            for(int comp=select+1;comp<size;comp++){
                if(items[select]>items[comp]){
                    items[select]^=items[comp];
                    items[comp]^=items[select];
                    items[select]^=items[comp];
                }
            }
        }
    }
	public static void main(String[] args) {
		int[] arr = {12, 67, 92, 7, 14, 21, 4};
		System.out.println(Arrays.toString(arr));
		selection(arr);
		System.out.println(Arrays.toString(arr));
	}
}