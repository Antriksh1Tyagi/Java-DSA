import java.util.*;


public class Day1 {
    public static void main(String args[]){
        System.out.println("AT");
        int a=10;
        int b=29;
        int multiple=a*b;
        System.out.println("The multiple of a and b is: "+multiple);

        {Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter the first string with spaces: ");

        String s1=sc.nextLine(); //to take input with spaces

        System.out.println("Enter the first string without spaces: ");

        String s2=sc.next(); //to take input without spaces
        
         System.out.println("Enter the first number: ");

        int num1=sc.nextInt();

         System.out.println("Enter the second number: ");

        int num2=sc.nextInt();

        int sum=num1+num2;

        System.out.println("The sum of the two numbers is: "+sum);

        System.out.println("s1 is "+s1);

         System.out.print("s1 is "+s1);

        System.out.println("s2 is "+s2);
        



        sc.close();
    }
}}