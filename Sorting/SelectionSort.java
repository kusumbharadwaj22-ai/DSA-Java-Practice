import java.util.*;

public class SelectionSort{
    public static void main(String[] args) {
        int[] arr={7,3,4,1,5};
        for (int i=0; i<arr.length-1; i++){
            int min=i; //min index each traversal

            for (int j=i+1; j<arr.length; j++){
                if (arr[j]<arr[min])
                    min=j;
            }
            int temp=arr[i];
            arr[i]=arr[min];//update initial element to minimum
            arr[min]=temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}