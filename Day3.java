// import java.util.Scanner;

// public class Day3 {

//     public static void main(String args[]) {
    
//         Scanner sc = new Scanner(System.in);

//         int n;
//         int j=0;

//         System.out.println("Enter the number of iterations:");

//         n = sc.nextInt();

//         sc.close();

//         for(int i=1; i<=n; i+=2){
       

//          j+=i ;
//     }

//     System.out.println("The sum of first " + n + " numbers is: " + j);
    
// }}



//q2


import java.util.Scanner;

public class Day3 {

    public static void main(String_notes args[]) {
    
        Scanner sc = new Scanner(System.in);

        int n;
        int j=0;

        System.out.println("Enter the number of iterations:");

        n = sc.nextInt();

        sc.close();

        for(int i=2; i<n/2; i++){


            
            if(n%i==0){
                 j+=1 ;
                
            }
         
    }

    if(j==0){
        System.out.println(n + " is a prime number.");
    }
    else{
        System.out.println(n + " is not a prime number.");
    }
    
}}
