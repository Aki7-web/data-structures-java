package PriorityQueue;
import java.util.*;

//in PQ
//add, remove- O(n), is number of elements already existing in a pq
//peek- O(1)

public class PQ {

    static class Student implements Comparable<Student>{
        String name;
        int rank;
        public Student(String name, int rank){
            this.name=name;
            this.rank=rank;
        }

        @Override 
        public int compareTo(Student s2){
            return this.rank- s2.rank;
        }
    }
    public static void main(String[] args) {

        //NORMAL INTEGER PARAMETER

        // PriorityQueue<Integer> pq= new PriorityQueue<>();
        // pq.add(5);
        // pq.add(3);
        // pq.add(1);
        // while(!pq.isEmpty()){
        //     System.out.println(pq.peek());
        //     pq.remove();
        // }


        //NOW WE PASS A CLASS THAT NEED TO BE PRIORITISED RELATED TO SOME INFO

        PriorityQueue<Student> pq= new PriorityQueue<>(Comparator.reverseOrder()); //reverse order for descending priority
        //normal high priority is for smaller integer
        pq.add(new Student("aki", 7)); //add- O(n)
        pq.add(new Student("dev", 2));
        pq.add(new Student("chetna", 1));
        while(!pq.isEmpty()){
            System.out.println(pq.peek().name+ pq.peek().rank); //peek-O(1)
            pq.remove(); //remove- O(n)
        }
    }


}
