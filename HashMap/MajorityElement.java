package HashMap;
import java.util.*;

public class MajorityElement {
    public static void MajorityEle(int arr[]){
        HashMap<Integer,Integer> hm= new HashMap<>();
        for(int i=0;i<arr.length;i++){ 
            if(hm.containsKey(arr[i])){
                hm.put(arr[i], hm.get(arr[i])+1);
            }else{
                hm.put(arr[i], 1);
            }
        }

        //for(i=0;i<n;i++){
        //hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
        //}

        //hm.getOrDefault(arr, 0);{ if value exist return it, if not u can make it return something defauly other than null}

        int n=arr.length;
        Set<Integer> s= hm.keySet();
        for (Integer k : s) { //for(Integer k: hm.keySet()) so set is not required to made in the previous line
            if(hm.get(k)>n/3){
                System.out.print(k+",");
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={ 1,1,5,1,5,5,5,1,1,1,3,3};
        MajorityEle(arr);
    }
}
