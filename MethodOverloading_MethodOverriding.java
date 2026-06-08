import java.util.Scanner;


class Calculator{

    int add(int x,int y){
        return x+y;

    }

    double add(double x,double y){
        return x+y;
    }

    int add(int x,int y,int z){
        return x+y+z;
    }




}

class Advancedcalculator extends Calculator{

       @Override
       int add(int x, int y) {
        System.out.println("Overriding");
           
           return x*y;

       }}























class  MethodOverloading_MethodOverriding {
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);


        Calculator cl1=new Calculator();

        Advancedcalculator adc=new Advancedcalculator();


        //overloading

        int a=cl1.add(sc.nextInt(),5);
        int b=cl1.add(4,7,8);
        double c=cl1.add(2.01,2.89);


        //overrriding
        int z=adc.add(sc.nextInt(),5);

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(z);

        sc.close();




    }
    
}
