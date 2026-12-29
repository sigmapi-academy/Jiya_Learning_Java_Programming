package Recursion;


/**
 * Write a description of class MathFunctions here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MathFunctions
{
    public static long factorial(int x){
        if(x < 0){
            System.out.print("\nInvalid value!");
            return Long.MIN_VALUE;
        }
        if(x <= 1){ //base case
            return 1;
        }
        return x * factorial(x - 1); //recursive case
    }
    
    public static void show(int n){
        if(n == 0){
            return;
        }
        System.out.print(n + " "); //runs going down
        show(n - 1);
        System.out.print(n + " "); //runs comming back
    }
    
    public static void pattern(int n, int i){
        if(n == 0){
            return;
        }
        else{
            printSpaces(i);
            show(n);
            System.out.print("\n");
            pattern(n-1, i+1); //recursive call
        }
    }
    
    public static void printSpaces(int n){
        if(n == 0){
            return;
        }
        else{
            System.out.print("  ");
            printSpaces(n-1);
        }
    }
}