import java.util.*;

public class Maps {

    public static void main(String[] args) {

    Map<Integer,String> m=new HashMap<>();

    m.put(1,"chandu");

    m.put(2,"kumar");
    m.put(3,"singh");
    m.put(4,"rahul");
    m.put(5,"kishan");

    System.out.println(m);

    for(Map.Entry<Integer,String> e:m.entrySet()){

        System.out.println(e.getKey()+" : "+e.getValue());
    }

    }
    
    
}
