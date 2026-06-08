import java.util.Scanner;
// public class Day4 {
//     public static void main(String[] args) {
//         // code here
//         int sum=0;
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         sc.close();
//         while(n!=0){
            
//             sum+=n%10;
            
//             n/=10;
//         }

//         if (sum%5==0 && sum%6==0){
//             System.out.println( "YES");
//         }
//         else if (sum%6==0){
//              System.out.println( "MAYBE");
//         }
//         else{
//              System.out.println( "NO");
//         }


//     }
// }


//q2
public class Day4 {
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);

    int weight=sc.nextInt();

   
    sc.close();

    if ((weight%2==0 && weight!=2) && (1<=weight && weight<=100)){
        System.out.println( "YES");
    }
    else{
         System.out.println( "NO");
    }}}