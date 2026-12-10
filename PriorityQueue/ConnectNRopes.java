package PriorityQueue;
import java.util.*;

//n ropes of different lenghts need to be joined to form a single rope
//cost of joining 2 ropes= sum of their lenght
//we need to find min cost of joinin into total rope

public class ConnectNRopes {
    public static void main(String[] args) {
        int[] arr={2,3,3,4,6};
        int cost=0;
        int finCost=0;
        PriorityQueue<Integer> pq= new PriorityQueue<>();
        for(int i=0;i<arr.length;i++){
            pq.add(arr[i]);
        }
        while(!pq.isEmpty()){
            cost=pq.remove()+pq.remove();
            finCost+=cost;
            //System.out.println(cost);
            if(!pq.isEmpty()){
            pq.add(cost);
            }
        }
        System.out.println(finCost);


    }
    
}
