package MyArray.Sorting;
import java.util.*;


/**
 * Write a description of class SelectionSort here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SelectionSort
{
    public static void selectionSort(int A[]){
        int i, j, t, min;
        for(i = 0; i < A.length - 1; i++){
            min = i;
            for(j = i+1; j < A.length; j++){
                if(A[j] < A[min]){
                    min = j;
                }
            }
            t = A[i];
            A[i] = A[min];
            A[min] = t;
        }
    }
    
    public static void main(String[] args){
        ArrayUtility au = new ArrayUtility();
        Scanner sc = new Scanner(System.in);
        System.out.print("\fEnter number of elements in Random array: ");
        int size = sc.nextInt();
        int[] A =au.createRandomArray(size);
        au.printArray(A, "Array Before Sorting: ");
        selectionSort(A);
        au.printArray(A, "Array After Sorting: ");
    }
}