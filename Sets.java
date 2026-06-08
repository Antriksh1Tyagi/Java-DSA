import java.util.*;

public class Sets {


    //1346 and 663 leetcode

    public static void main(String[] args) {
        
        Set<String> a = new HashSet<>();

        Set<String> b = new TreeSet<>();

        a.add("rahul");
        a.add("harsh");
        a.add("rohit");
        a.add("mine");
        a.add("mine");
        a.add("popo");


        b.add("rah");
        b.add("arsh");
        b.add("rohi");
        b.add("my");
        b.add("my");
        b.add("pop");


        System.out.println(a);

        System.out.println(b);

        if(a.contains("Rohit")){
            System.out.println("yosh");
        }

        else{
            System.out.println("nope");
        }



    }
    
}
