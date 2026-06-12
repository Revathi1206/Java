package Java.DSA;

import java.util.*;

public class Secondlargest{
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int largest=arr[0];
        int secondLargest=-1;

        ////////////////////////////////Optimal//////////////////////////////

        // for(int i=0;i<arr.length;i++){
        //     if(arr[i]>largest){
        //          secondLargest=largest;

        //          largest=arr[i];
        //     }
        //      else if(arr[i]<largest){
        //         if(secondLargest<arr[i]){
        //             secondLargest=arr[i];
        //         }
        //      }
        // }



        ////////////////////////////Better///////////////////////

        for(int i=0;i<n;i++){
            if(arr[i]>largest) largest=arr[i];
        }

        for(int i=0;i<n;i++){
            if(arr[i]!=largest && arr[i]>secondLargest) secondLargest=arr[i];
        }



        System.out.println(secondLargest);
    }
  
}