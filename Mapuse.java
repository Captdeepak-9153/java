
import java.util.HashMap;
import java.util.Map;

public class Mapuse {
    public static void main(String[] args) {
        Map <String,Integer> studentsMap = new HashMap<>();
        studentsMap.put("deepak", 1);
        studentsMap.put("rahul", 2);
        studentsMap.put("mohit", 3);
        studentsMap.put("dipesh", 4);
        studentsMap.put("Tapas", 5);
       // studentsMap.put("rahul", 3);//by this its get updated

       // System.out.println(studentsMap);
        //System.out.println(studentsMap.get("deepak"));

        //System.out.println(studentsMap.keySet());
        //System.out.println(studentsMap.values());

        for(String name : studentsMap.keySet()){
            System.out.println(name + " : " + studentsMap.get(name));
        }
        
    }
    
}
