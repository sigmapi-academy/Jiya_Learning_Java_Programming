package MyArray.Searching;
import java.util.*;
import MyArray.Sorting.*;
/**
 * Write a description of class LinearSearch here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class LinearSearch
{
    public static int linearSearch(int a[], int se){
        int i;
        for( i = 0; i < a.length; i++){
            if(a[i] == se){
                return i;
            }
        }
        //for loop ends meaning the value of 'se' is not present;
        return -1;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("\fEnter number of elements:");
        int num = sc.nextInt();
        ArrayUtility ob = new ArrayUtility();
        int A[] = ob.createRandomArray(num);
        System.out.print("\nEnter search value: ");
        int item = sc.nextInt();
        int pos = linearSearch(A, item);
        if(pos > -1){
            System.out.print("\nElement found at postion: " + pos);
        }
        else{
            System.out.print("\nElement not found in the array");
        }
        
        ob.printArray(A, "Random array: ");
        
    }
}