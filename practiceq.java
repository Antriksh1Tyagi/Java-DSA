import java.util.*;


public class practiceq {

   // you are given a list of integers that contains many duplicates , remove duplicates.

    public static void main(String args[]){

      //   Scanner sc=new Scanner(System.in);
      //      String s= sc.nextLine();

      //      sc.close();
      //      String A = null;

      //      for(int i=0;i<s.length();i++){
      //        if(s.charAt(i)=='H' || s.charAt(i)=='Q' || s.charAt(i)=='9'){

      //           A= "YES";
      //           break;

      //        }

      //        else{
      //           A="NO";
                
      //        }

             
             

      //      }

      //      System.out.println(A);



   
        List<Integer> a = new ArrayList<>(Arrays.asList(34, 32, 67, 45, 90, 12, 34, 32));
        List<Integer> b = new ArrayList<>();

        for (int i = 0; i < a.size(); i++) {
            int currentValue = a.get(i);
            
          
            if (!b.contains(currentValue)) {
                b.add(currentValue);
            }
        }
        
        System.out.println(b); 
    }
}




      
    
    

