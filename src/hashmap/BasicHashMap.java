package hashmap;

import java.util.HashMap;
import java.util.Map;


public class BasicHashMap {
    
    public static void main(String[] args) {
        Map<String, Integer> students = new HashMap<>();

        students.put("Shivam", 98);
        students.put("Vivek", 32);
        
        System.out.println("Students map: " + students);
        
        String searchKey = "Shivam";
        if (students.containsKey(searchKey)) {
            System.out.println(searchKey + "'s marks: " + students.get(searchKey));
        }
    }
}
