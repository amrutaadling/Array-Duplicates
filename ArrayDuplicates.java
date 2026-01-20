import java.util.ArrayList;
import java.util.Arrays;

public class ArrayDuplicates {
    public static ArrayList<Integer> findDuplicates(int[] arr) {
        ArrayList<Integer> list = new ArrayList<>();
        Arrays.sort(arr);

        for (int i = 0; i<arr.length-1; i++ ) {
            if (arr[i]==arr[i+1]) {
                list.add(arr[i]);
            }
        }

        return list;
    }
    public static void main(String[] args) {
        int arr[] = {1, 2, 6, 1, 5, 6, 7};
        System.out.println(findDuplicates(arr));
    }
}
