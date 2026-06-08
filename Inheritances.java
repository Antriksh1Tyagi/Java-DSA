class Animal{
    String name;



    void eat(){
        System.out.println("Animals eat ");
    }

}

class pets extends Animal{
    void pet(){
        System.out.println("pets are good!");
       

    }


     pets(String b,int w){

        System.out.println("the breed is "+b +" and weight is "+w);

       
        
     }
}



class rabbit extends pets{
    rabbit(String b, int w) {
         super(b, w);
       
    }

    void hop(){
    System.out.println(" hop !! hop !!");
    }
}













class Inheritances {
    public static void main(String[] args){

        rabbit r1=new rabbit("snow",7);
        // r1.hop();
        // r1.pet();
        r1.eat();



        


    }
}
