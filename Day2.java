//q1

import java.util.*;



public class Day2{

    public static void main(String_notes args[]){
    

        Scanner sc= new  Scanner(System.in);

        System.out.println("Enter first number:");

        int a = sc.nextInt();

        // System.out.println("Enter second number:");

        // int b = sc.nextInt();

        // System.out.println("Enter third number");

        // int c = sc.nextInt();

        sc.close();

        

        //   if (a>=b && a>=c && a==b){
        //     System.out.println("a and b are greatest numbers");
        // }
        //  else if (a>=b && a>=c && a==c){
        //     System.out.println("a and c are greatest numbers");
        // }
        //  else if (b>=a && b>=c && b==a){
        //      System.out.println("b and a are greatest numbers");

        // }
        // else if (b>=a && b>=c && b==c){
        //      System.out.println("b and c are greatest numbers");

        // }

        // else if (c>=a && c>b && c==a){
        //      System.out.println("c and a are greatest numbers");

        // }

        // else if (c>=a && c>b && c==b){
        //      System.out.println("c and b are greatest numbers");

        // }

        // else{
        //      System.out.println("ALL numbers are equal");

        // }
        

       
      
    


//q2


//   if (a>=90 && a<=100){
//             System.out.println("A");
//         }

//    else if (a>=80 && a<=89){
//             System.out.println("B");
//         }
//     else if (a>=70 && a<=79){
//             System.out.println("C");
//         }
//     else if (a>=60 && a<=69){
//             System.out.println("D");
//         }

//     else {
//             System.out.println("FAIL");
//         }

  

//     }}










    //q3


    //Write a Java program that:

// * Take one integer variable `x`
// * Use only `if-else` and operators
// * Check:

//   If `x` is divisible by both 3 and 5
//   * print `"FizzBuzz"`
//   * else if divisible by only 3 print `"Fizz"`
// else if divisible by only 5 print `"Buzz"`
//  otherwise print `"Number"`

if (a%3==0 && a%5==0){
    System.out.println("FizzBuzz");
}

else if (a%3==0){
    System.out.println("Fizz");
}

else if (a%5==0){
    System.out.println("Buzz");
}

else {
    System.out.println("Number");
}

    }}