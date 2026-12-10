package PriorityQueue;
import java.util.*;

//heap
//left child 2i+1, right child 2i+2, where i is root
//and if x is the child node, its parent is always: (x-1)/2;

public class Heaps {//for min heap
    static class Heap{
        ArrayList<Integer> arr= new ArrayList<>();

        public void add(int data){ //O(logn) adding is constyant time but correcting the heap takes time as the levels in the tree, i.e logn
            //first add
            arr.add(data);

            int x= arr.size()-1; //childs index that is inserted
            int par= (x-1)/2; //that childs parent index

            //now rearrange the heap
            while(arr.get(x)<arr.get(par)){// >sign for max heap
                //swap
                int temp= arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                //re give values
                x=par;
                par=(x-1)/2;
            }
        }

        public int peek(){//O(1)
            return arr.get(0);
        }

        //deleting in a heap means deleting the root, in min heap,
        //delleteing means deleting the min most element


        private void heapify(int i){
            int left= 2*i+1;
            int right=2*i+2;
            int minIdx=i;

            if(left<arr.size() && arr.get(left)<arr.get(minIdx)){ // > sign for descending(max heap)
                minIdx=left;
            }
            if(right<arr.size() && arr.get(right)<arr.get(minIdx)){// >
                minIdx=right;
            }
            

            if(minIdx!=i){
            int temp=arr.get(i);
            arr.set(i, arr.get(minIdx));
            arr.set(minIdx, temp);

            heapify(minIdx);
            }

        }

        public int remove(){ //O(logn)
            int data=arr.get(0);

            //swap
            int temp=arr.get(0);
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1, temp);

            //remove
            arr.remove(arr.size()-1);

            //heapify
            heapify(0);

            return data;
        }

        public boolean isEmpty(){
            return arr.size()==0;
        }

    }

    public static void main(String[] args) {
        Heap h= new Heap();
        h.add(3);
        h.add(2);
        h.add(8);
        h.add(1);

        while(!h.isEmpty()){
            System.out.print(h.peek()+" ");
            h.remove();
        }
    }
    
}
