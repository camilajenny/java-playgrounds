package playground.ds;

import java.util.HashMap;
import java.util.HashSet;

public class ConcurrentModification {
    public static void main(String[] args) {
        var map = new HashMap<String, Integer>();
        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);

        var iter = map.keySet().iterator();
        while(iter.hasNext()) {
            var key = iter.next();
            if(key.equals("two")) {
                iter.remove();
            }
        }



//        map.remove("one");
        map.entrySet().removeIf(e -> e.getKey().equals("two"));
        map.entrySet().remove(new HashMap.SimpleEntry<>("one", 1));

        for(var entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
