package HashMap;
import java.util.*;

//HASHMAP IMPLEMENTATION FROM SCRATCH
//USING ARRAY OF LINKED LIST IS ALSO IMPORTANT, CODE NOT WRITTEN YET,IN VIDEO
//time complx O(lamda), lamda=n/N, n total key value pairs, N number of buckets in array 
//and lamda is always less than a threshhold constant so it is generally taken as O(1)
//worst case time complx is O(n), where hashing function gives the same bucket index
//so all key,value are stored in same index as a linked list so traversal there gives O(n)

//hashmap knows the location of elements properly so constant time taken to find out info

public class HashMapp {
    public static void main(String[] args) {
        HashMap<String,Integer> hm= new HashMap<>();
        hm.put("aki", 7);//O(1)
        hm.put("som",5);
        hm.put("dev", 23);
        System.out.println(hm);
       // System.out.println(hm.get("dev"));//O(1)
        //System.out.println(hm.remove("aki"));//O(1)
        //System.out.println(hm.containsKey("aki"));//O(1)
        //hm.size()
        //hm.isEmpty()
        //

        //iteration on hashmap
        Set<String> keys= hm.keySet(); //O(1) an array where keys get stored

        for (String k : keys) { //for each key in the array / set of keys
            System.out.println(k+hm.get(k));
        }



    }
}
