import java.util.*;

public class Day_5 {
    public static void main(String_notes[] args) {
//         int arr[];

//         Scanner sc= new Scanner(System.in);
//         System.out.println("Enter the number of elements:");
//          int n = sc.nextInt();

//         arr = new int[n];
  
//         for (int i = 0; i < n; i++) {

//             if (i == 0 || i==1) {
//                 arr[i] = i;
            
//             } else {
//                 arr[i] = arr[i - 1] + arr[i - 2];
//             }
//         }
//         System.out.println("The fibonacci sequence is:");
//         for (int j = 0; j < n; j++) {
//             System.out.println(arr[j]);
//         }

       
// sc.close();


int[] arr;

Scanner sc= new Scanner(System.in);
System.out.println("enter no. of elements");
int n = sc.nextInt();
arr= new int [n];

for(int i=0;i<n;i++)

    if(i==0 || i==1){
        arr[i]=i;
    } else {
        arr[i]=arr[i-1]+arr[i-2];
    }

    sc.close();
    
for(int i=0;i<n;i++)
    System.out.println(arr[i]);
}}

    



