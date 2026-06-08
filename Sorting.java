import java.util.*;

public class Sorting {






   

    


    public static void main(String [] args) {

        Scanner sc =new Scanner(System.in);

        int a = sc.nextInt();

        int[] n = new int[a];

        for(int i=0;i<n.length;i++){
            n[i]=sc.nextInt();
        }


sc.close();

 //SELECTION SORT





        // for(int i=0;i<n.length-1;i++){
        //    int minimum=i;

        //     for(int j=i+1;j<n.length;j++){
              
        //         if(n[j]<n[minimum]){
        //             minimum=j;
        //         }
        //     }
        //             int temp=n[i];
        //             n[i]=n[minimum];
        //             n[minimum]=temp;
           
            
        //     }

        
        // for(int i=0;i<n.length;i++){
        //     System.out.print(n[i]+" ");
        // }




//BUBBLE SORT




        // for(int i=n.length-1;i>=0;i--){
        //     for(int j=0;j<i;j++){

        //         if(n[j]>n[j+1]){

        //             int temp=n[j];
        //             n[j]=n[j+1];
        //             n[j+1]=temp;
        //         }
        //     }
        // }
        // for(int i=0;i<n.length;i++){
        //     System.out.print(n[i]+" ");
        //  }




        //INSERTION SORT


        // for(int i=1;i<n.length;i++){

        //     int key=n[i];
        //     int j;

        //     for(j=i-1;j>=0 && n[j]>key;j-- ){
        //         n[j+1]=n[j];
            

        //     }
        //     n[j+1]=key;
        // }

        //  for(int i=0;i<n.length;i++){
        //      System.out.print(n[i]+" ");
        //  }
        

     

        

        


       
    }
    
}
