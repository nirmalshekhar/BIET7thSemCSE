package Day4;
import java.util.Arrays;
//Time-> O(n^2)  Space-> O(1)
//start to sort from first
public class SelectionSort {
    public static void selectionsort(int []arr) {
        for (int i = 0; i < arr.length; i++) {
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;

        }
    }
    public static void main(String[] args) {
        int []arr={77,18,45,17,10,63};
        System.out.println(Arrays.toString(arr));
        selectionsort(arr);
        System.out.println("After sorting");
        System.out.println(Arrays.toString(arr));
    }

}

