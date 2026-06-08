import java.util.*;

public class Solving {

    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- > 0){
            int n = sc.nextInt();
            int ones = 0;
            int twos = 0;
            int zeroes = 0;

            for(int i = 0; i < n; i++){
               
                int takeout = sc.nextInt();

                if(takeout == 0){
                    zeroes++;
                }
                else if(takeout == 1){
                    ones++;
                }
                else if(takeout == 2){
                    twos++;
                }
            }

            while(true){
                if(ones > 0 && twos > 0){
                    zeroes++;
                    ones--;
                    twos--;
                }
                else if(ones >= 3){
                    zeroes++;
                    ones -= 3; 
                }
                else if(twos >= 3){
                    zeroes++;
                    twos -= 3; 
                }
                else{
                    break; 
                }
            }

            System.out.println(zeroes);
        }
        sc.close();
    }
}


// int count=0;
        
        // for(int i=0;i<n;i++){
        //     int a = sc.nextInt();
        //     int b = sc.nextInt();
        //     int c = sc.nextInt();

        //     if(a+b+c>=2){
        //         count++;
        //     }
        // }

        // System.out.println(count);

       
            
