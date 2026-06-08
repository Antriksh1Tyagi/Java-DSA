import java.util.*;



//q1
public class Day7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // int n=sc.nextInt();
        // int j=0;
        // while(j<=n){
        
        

       
        // String str1=sc.nextLine();
        // int a=str1.length();
       
        
        // int sum=0;


        // for(int i=1;i<a-1;i++){

        //     sum+=1;
          
        //         }

        //         if(a>10){

        //         System.out.println("" + str1.charAt(0) + sum + str1.charAt(a - 1));
        //     }
        //         else{
        //             System.out.println(str1);
        //         }
        //         j++;
        
        // }



        //q2

        // String str1=sc.nextLine();

        // int a=str1.length();

        // str1=str1.substring(0,1).toUpperCase()+str1.substring(1,a);

        // System.out.println(str1);



        //q3
    //     String str1=sc.nextLine();

    //     int a=str1.length();
    //    int  lower=0;
    //     int upper=0;

    //     for(int i=0;i<a;i++){
    //         int ch=str1.charAt(i);

    //         if(Character.isUpperCase(ch)){
    //             upper++;


    //         }
    //         else if(Character.isLowerCase(ch)){
    //             lower++;
    //         }
    //     }

    //     if(upper>lower){
    //         System.out.println(str1.toUpperCase());
    //     }
    //     else if(upper<lower){
    //         System.out.println(str1.toLowerCase());
    //     }
    //     else if(upper==lower){
    //         System.out.println(str1.toLowerCase());
    //     }


    //q4

   
    
   
    int count=0;
    String str1=sc.next();
    int n=str1.length();
    
        for(int i=0;i<n-1;i++){
        char A=str1.charAt(i);
        char B= str1.charAt(i+1);
        

        if(A==B ){
              count+=1;

           
            
            
        }
        else{
             continue;
          
        }




    }


System.out.print(count);

sc.close();

     }}
    