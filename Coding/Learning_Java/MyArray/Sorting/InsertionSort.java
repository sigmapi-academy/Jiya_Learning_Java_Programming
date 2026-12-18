package MyArray.Sorting;


/**
 * Write a description of class InsertionSort here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class InsertionSort
{
    public static void insertionSort(int A[]){
        int i, j, key;
        for(i = 1; i < A.length; i++){
            for(key = A[i], j = i - 1; j >= 0 && A[j] > key; j--){
                A[j+1] = A[j]; //shifting element to next cell or location
            }
            A[j+1] = key; //inserting the key at appropriate position.
        }
    }
    
    public static void main(String[] args){
        System.out.print("\fEnter number of elements: ");
        int num = new java.util.Scanner(System.in).nextInt();
        ArrayUtility obj = new ArrayUtility();
        int A[] = obj.createRandomArray(num);
        obj.printArray(A, "Array before sorting:");
        insertionSort(A);
        obj.printArray(A, "Array after sorting: ");
    }
}