package LabTask;


import java.util.Scanner;
public class labtask01{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("N = ");
        int N = sc.nextInt();
        int [] arr = new int[N+1];

        for(int i = 0; i<N; i++){
            System.out.print("Enter a number: ");
            int num = sc.nextInt();
            arr[i] = num;
        }

        System.out.println("Enter another number: ");
        int newNum = sc.nextInt();
        arr[N] = newNum;

        System.out.println("The elements of the array are: ");
        for(int i = 0; i<N; i++){
            System.out.println(i+ ": "+arr[i]);
        }

    
        System.out.println("After resizing the array: ");
        for(int i = 0 ; i<=N ; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
