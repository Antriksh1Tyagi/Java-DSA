

    class Aquarium{
        static String name="At";

        
    

        // Aquarium(){
        //     this("eel",3,4000);
             
        // }

        // Aquarium(String name,int quantity,int price){
        //     System.out.println(name+","+quantity+","+price);
           
          
        
           
           
        // }

         static void name(){
            System.out.println(name);
    
    
    }}

      class Student{
            

            static int roll =90;
            // int,double,;float -> data types

            Integer a1 =Integer.valueOf(9);
            Integer a2 =Integer.valueOf(90);

            

            static void roll(){
                System.out.println(roll);
            }
            
            
             void display(){
             
            if(a1.equals(a2)){
                System.out.println("Equal");

          }
        
        else{
            System.out.println("Not Equal");}}}

      

        class Oops{
            public static void main(String[] args) {

                Aquarium.name();
                System.out.println(Aquarium.name);


                Student.roll();

                Student s1 = new Student();
                s1.display();


                // Aquarium a1=new Aquarium(); //instance of a class

               


                // a1.name="Gold Fish";
                // a1.quantity=10;
                // a1.price=1000;


                //System.out.println(a1);

             
            }
        }
    
    
    
