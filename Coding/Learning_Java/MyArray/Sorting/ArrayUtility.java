package MyArray.Sorting;
import java.util.*;


/**
 * Write a description of class ArrayUtility here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ArrayUtility
{
    public void printArray(int A[], String msg){
        System.out.print("\n" + msg + "\n[");
        int i; 
        for(i = 0; i < A.length - 1; i++){
            System.out.print(A[i]+", ");
        }
        System.out.print(A[i]+"]\n");
    }
    
    public int[] createRandomArray(int size){
        int A[] = new int[size];
        Random r = new Random();
        int i;
        for(i = 0; i < size; i++){
            A[i] = r.nextInt(10, 1000);
        }
        return A;
    }
}