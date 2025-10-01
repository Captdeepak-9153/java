import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;


public class collection {

    public static void main(String[] args) {
    //     Collection<Integer> nums =  new ArrayList<>();
    //     nums.add(1);
    //     nums.add(2);
    //     nums.add(3);
    //     nums.add(4);

    //     for(Object o : nums){
    //         System.out.println(o);
    //     }
    //o/p- 1 2 3 4
    // }

    //list is more functional in terms of collection
    // List<Integer> nums =  new ArrayList<>();
    //     nums.add(1);
    //     nums.add(2);
    //     nums.add(3);
    //     nums.add(4);

    //     // for(Object o : nums){
    //     //     System.out.println(o);
    //     // }
    //     System.out.println(nums.get(2));


    //hash set is used to store unique values
    // Set<Integer> nums =  new HashSet<>();
    //     nums.add(15);
    //     nums.add(2);
    //     nums.add(33);
    //     nums.add(4);
    //     nums.add(45);// we cannot add duplicate values in set


    //     for(int  n : nums){
    //         System.out.println(n); // it will print the values in random order and it have no index and no duplicate values
        
    // }

    //Tree set used for sorting the values

    Set<Integer> nums =  new TreeSet<>();
        nums.add(15);
        nums.add(2);
        nums.add(33);
        nums.add(4);
        nums.add(4);
        nums.add(45);// we cannot add duplicate values in set


        for(int  n : nums){
            System.out.println(n); // it will print the values in sorted order and it have no index and no duplicate values
        
    }
    System.out.println(nums.hashCode());
    
    }
}
