package lab01;
import java.util.Arrays;

public class ArrayOperations {
    public static void main(String[] args) {
        int[] my_array = {4,3,2,1};
        
        quickSort(my_array, 0, my_array.length - 1);
        
        // In mảng siêu tốc bằng class Arrays
        System.out.println("Mảng sau khi sắp xếp: " + Arrays.toString(my_array)); //

        int sum = 0;
        for(int i : my_array) {
            sum += i;
        } float avg = (float) sum/my_array.length;

        System.out.println("Tổng: " + sum + ", " + "Trung bình: " + avg); 
    }

    static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi);      // Lưu ý: Hoare bao gồm cả pi ở nửa trái
            quickSort(arr, pi + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[low]; // Chọn phần tử đầu tiên làm chốt
        int i = low - 1;
        int j = high + 1;

        while (true) {
            do{
                i++;
            } while(arr[i] < pivot);
            do{
                j--;
            } while(arr[j] > pivot);
            if(i >= j) return j;
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}