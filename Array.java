import java.util.Arrays;
public class Array {
    public static void main(String_notes[] args) {

        // Declare and initialize an array
        int[] arr = {10, 20, 30, 40};
        int a=0;

        // Accessing array elements
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
            
            a+=arr[i];
        }


        System.out.println("the sum of array is: " );
        System.out.println("Sum: " + a);
         System.out.println("the average of array is: " + a/arr.length);


        for (int j = arr.length - 1; j >= 0; j--) {
            System.out.println(arr[j]);
            
        }
        // Sorting the array
        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));

// Reversing the array(not working)
         for (int i = 0; i < arr.length; i++) {

            int temp=arr[i];
            arr[i]=arr[arr.length-1];
            arr[arr.length-1]=temp;

            


    }
        System.out.println("Reversed Array: " + Arrays.toString(arr));


    }

}



