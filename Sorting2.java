import java.util.*;

public class Sorting2{

   

    public static void main(String[] args) {

         Scanner sc=new Scanner(System.in);

         System.out.println("enter size of unsorted array:");

        int n=sc.nextInt();
        // Create an unsorted test array
        int[] Array = new int[n];

        for(int i=0;i<n;i++){
            System.out.println("enter element:");

            Array[i]=sc.nextInt();


        }
        sc.close();
        
        System.out.println("unsorted Array: " + Arrays.toString(Array));
        
       
        mergeSort(Array, 0, Array.length - 1);
        
        System.out.println("sorted Array:   " + Arrays.toString(Array));
    }


public static void mergeSort (int[] a,int left,int right){

    if(left>=right){
        return;
    }
 int mid= left + (right - left) / 2;

 
 mergeSort(a,left,mid);
 mergeSort(a, mid+1, right);
 merge(a,left,mid,right);

 

    





    
}

public static void merge(int[] a, int left, int mid, int right){
    int leftsize=mid-left+1;
    int rightsize=right-mid;

    int[] leftArray = new int[leftsize];
    int[] rightArray =new int[rightsize];

    for(int i=0;i<leftsize;i++){
        leftArray[i]=a[left+i];
    }
    for(int j=0;j<rightsize;j++){
        rightArray[j]=a[mid+1+j];
    }

    int i=0; int j=0; int k=left;

    while(i<leftsize && j<rightsize){
        if(leftArray[i]<=rightArray[j]){
            a[k]=leftArray[i];
            i++;
        }
        else{
            a[k]=rightArray[j];
            j++;
        }
        k++;
        }
        while(i<leftsize){
            a[k]=leftArray[i];
            i++;
            k++;

        }
        while(j<rightsize){
            a[k]=rightArray[j];
            j++;
            k++;
        }
    }







}



    
