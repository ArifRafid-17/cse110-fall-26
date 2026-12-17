package LabTask;

//bug ache have to fix
public class labtask04 {
    public static void main(String [] args){
        int [] arr = {23,100,23,56,100};
        int [] newArr = new int [arr.length];
        int count = 0;

        System.out.println("Input array:");
        for(int i = 0; i<arr.length; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();

        for(int i = 0; i<arr.length; i++){
            for(int j = 0; j<arr.length; j++){
                if(i!=j && arr[i]!=arr[j]){
                    newArr[j] = arr[j];
                    count++; 
                }
            }
        }

        System.out.println("New Array: ");

        for(int i = 0; i<count; i++){
            System.out.println(newArr[i]+ " ");
        }

        System.out.println();
    } 
}
