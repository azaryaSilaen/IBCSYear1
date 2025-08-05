package OOP7A;/*
Author: Azarya Silaen
 */

public class BinarySearch {
    public static void main(String[] args) {
        int arr[] = {-4, -2, 5, 7, 14, 16, 19};
        int found = binarySearch(arr,19,0,arr.length-1);
        System.out.println(found);
    }

    public static int binarySearch(int arr[], int search, int start, int end) {
        if (search == arr[(start+end)/2]) {
            return (start+end)/2;
        }
        else if(start == end) {
            return -1;
        }
        else if (search > arr[(start+end)/2]) {
            return binarySearch(arr, search, (start+end)/2+1 , end);
        }
        else  {
            return binarySearch(arr, search, start , (start+end)/2+1);
        }


    }

}
