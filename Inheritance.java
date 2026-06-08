class Vehicle{

    int engine;
    int wheels;
    int colour;
    int Brake;

   

    void run(){
        System.out.println("running");
    }

    void brake(){
        System.out.println("breaking");
    }}

     class Car extends Vehicle{
       
        
        Car(){
            super();
             wheels =4;
             colour =5;
             Brake = 2;
             engine = 56;
            
        }

        


        void display(){
            System.out.println(engine);
        }
        

        
    

        

       



    }

   

    class Scooter extends Vehicle{
         Scooter(){
             wheels =796;
             colour =8697;
             Brake = 89;
             engine = 6;
             super.brake();
        }
      


        void display(){
            System.out.println(engine);
        }

    }

    



class Inheritance{

    public static void main(String[] args) {

        Car c1 = new Car();
        c1.brake();
        c1.run();
        c1.display();

        Scooter s1 = new Scooter();
        s1.brake();
        s1.run();       
        s1.display();

    }}