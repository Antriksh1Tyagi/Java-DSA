import java.util.*;


public class Dayidk {

    public static void main(String[] args) {
        Set<Integer> keys = new HashSet<>(Arrays.asList(8,9,1));
        List<Integer> values = new ArrayList<>(Arrays.asList(1, 2, 3));

        Map<Integer, Integer> map = new HashMap<>();
        
     
        List<Integer> keyList = new ArrayList<>(keys);

        for (int i = 0; i < keyList.size(); i++) {
            map.put(keyList.get(i), values.get(i));
        }

        System.out.println(map); 
    }
}


