import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.Iterator;

public class Understanding {
    public static void main(String[] args) {
        Map<String, Integer> map = new TreeMap<>();
        map.put("Vusal", 18);
        map.put("Ali",21);
        map.put("Huseyn", 14);

        Set<String> keySet = map.keySet();
        Iterator<String> it = keySet.iterator();
        while(it.hasNext()){
            String key = it.next();
            System.out.print(" [" + key + ":" + map.get(key) + "] ");
        }
        System.out.println();

        for(Map.Entry<String, Integer> entry : map.entrySet() ){
            System.out.print(" [" + entry.getKey() + ":" + entry.getValue() + "] ");
        }

    }
}
