// This program checks if it's possible to arrange the given number of red, green, and blue lamps such that no two lamps of the same color are adjacent.
import java.util.Scanner;

public class Day6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    //     String str=sc.nextLine();
    //     StringBuilder var1 = new StringBuilder(str);

    //  if(var1.toString().toLowerCase().equals(var1.reverse().toString().toLowerCase())){
        
    //      System.out.println("Palindrome");
    //  }
    //  else{
    //      System.out.println("Not a Palindrome");
    //  }


    String str1=sc.nextLine();

    int a=str1.length();
    

    //  if(str1.toLowerCase().equals(str2.toLowerCase())){
    //         System.out.println("0 ");
            
    //     }
    //     else if(str1.toLowerCase().compareTo(str2.toLowerCase()) > 0){
    //         System.out.println("1");
    //     }
    
    //     else if(str1.toLowerCase().compareTo(str2.toLowerCase()) < 0){
    //         System.out.println("-1");
    //     }

    // for(int i=0;i<str1.length();i++){
    //     if(str1.charAt(i)==str2.charAt(i)){
    //         System.out.println("0 ");
            
    //     }
            
        
    //     else if(str1.charAt(i)>str2.charAt(i)){
    //         System.out.println("1");
    //         break;
    //     }
    
    //     else if(str1.charAt(i)<str2.charAt(i)){
    //         System.out.println("-1");
    //         break;
    //     }}
    
    sc.close();



       

    if(a%2==0){
        System.out.println("IGNORE HIM!");
    }
    else if (a%2!=0){
         System.out.println("CHAT WITH HER!");}
   }}