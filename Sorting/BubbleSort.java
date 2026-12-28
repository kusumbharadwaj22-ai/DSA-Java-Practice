import java.util.*;
public class BubbleSort {
    public static void main(String[] args) {
        int[] arr={7, 3, 1, 2};
        for (int i=arr.length-1; i>0; i--){
            boolean swap=false;
            for (int j=0; j<i; j++){

                if (arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;

                    swap=true;
                }
            }
            if (!swap)
                break;
        }
        System.out.println(Arrays.toString(arr));
    }
}