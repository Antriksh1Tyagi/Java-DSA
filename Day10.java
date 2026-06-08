import java.util.Scanner;

class Printer{

    int printDocument(int numberOfCopies){
        
        return numberOfCopies;

        

    }


    double printDocument(double numberOfCopies){
       
         return numberOfCopies;
        

      

    }}


class Printer2 extends Printer{

    @Override

    int printDocument(int numberOfCopies){

        
         
        return numberOfCopies*10;


    }

}
        
























class Day10 {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in); 

        // Printer pt1=new Printer();

        







        
        // System.out.println("in int: "); 

        // int a=(pt1.printDocument(sc.nextInt()));

        // System.out.println("in double: ");

        // double b=(pt1.printDocument(sc.nextDouble()));



         Printer2 pt2=new Printer2();

        System.out.println("overriding in int: ");

        System.out.println(pt2.printDocument(sc.nextInt()));





        sc.close(); 


        // System.out.println(a);
        // System.out.print(b);




    
    }


    
}
