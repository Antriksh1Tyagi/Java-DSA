import java.util.*;

public class ArrayListExample {

    public static void main(String[] args) {

        // List<String> a = new ArrayList<>();

        // a.add("kkk");
        // a.add("ajiwojfi");
        // a.add("ui");
        // a.add("you");
        // a.add("why");
        // a.add("trash");
        // a.set(2,"chandu");
        // a.remove(3);
        // a.sort(null);

        // System.out.println(a);
        // System.out.println(a.get(2));

        // Collections.sort(a); // purana method
        // a.sort(null);
        // a.sort(Comparator.naturalOrder());

        // for(String s:a){

        // System.out.println("Language: "+s);

        // }

        // List<Integer> b = new ArrayList<>();

        // b.add(56);
        // b.add(78);
        // b.add(90);
        // b.add(9);
        // b.add(23);
        // b.add(12);
        // b.set(2,7);

        // b.sort(null);

        // Collections.sort(b);

        // // System.out.println(b);
        // // System.out.println(b.get(2));

        // Collections.sort(b); // purana method
        // b.sort(null);
        // b.sort(Comparator.naturalOrder());

        // for(int i=0 ; i<b.size();i++){

        // System.out.println("Marks : "+b.get(i));
        // }

        // for(Integer s:b){

        // System.out.println("Marks : "+s);

        // }

        List<String> c = new ArrayList<>();
        List<String> d = new ArrayList<>();
        boolean e;
        c.add("rahul");
        c.add("harsh");
        c.add("rohit");
        c.add("mine");

        d.add("rahul");
        // d.add("kishan");
       
        d.add("lionel kaka");

        e = c.containsAll(d) ;

        System.out.println(e);

    }
}
