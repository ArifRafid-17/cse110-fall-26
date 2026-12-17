package LabTask;

import java.util.Scanner;
public class labtask02 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array:");
        int N = sc.nextInt();

        int [] arr = new int [N];
        int [] newArr = new int [N];

        for(int i = 0; i < N; i++){
            System.out.print("Enter a number:");
            int num = sc.nextInt();
            arr[i] = num; 
        }

        for(int i =0 ; i<N; i++){
            newArr[i] = arr[N-1-i];
        }

        System.out.println("Reversed using a new Array: ");
        for(int i = 0; i<N ; i++){
            System.out.print(newArr[i]+ " ");
        }
        System.out.println();

        for(int i = 0 ; i<N; i++){
            if(i == N/2){
                break;
            }
            int temp = arr[i];
            arr[i] = arr[N-1-i];
            arr[N-1-i] = temp;
        }

        System.out.println("Reversed the original array: ");
        for(int i = 0; i<N; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();




        
    }
}
