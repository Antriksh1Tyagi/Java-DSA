class Shapes{

    String colour="chrome";

    Shapes(String c){
        this.colour=c;

    }
}

class Sizes extends Shapes{

    Sizes(String g) {
        super(g);
        String x = "cyan";
        g=x;
       
    }

    

   

   

    

     
}


class Heights extends Sizes{

    

    

    Heights(String c) {
        super(c);
        String y="cream";
        c=y;
         System.out.println("the color is "+c);
    }

    void Height() {
       
    }
        
         
    
}




















class Shape {

    public static void main(String [] args){

    Heights h1=new Heights("");

    h1.Height();
    
}}
