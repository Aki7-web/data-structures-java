package PriorityQueue;

import java.util.PriorityQueue;

public class Soldiers {
    static class Row implements Comparable<Row>{
        int n;
        int idx;
        public Row(int n, int idx){
            this.n=n;
            this.idx=idx;
        }

        @Override
        public int compareTo(Row r2){
            if(this.n==r2.n){
                return this.idx-r2.idx;
            }

            return this.n-r2.n;
        }
    }

    public static void main(String[] args) {
        int army[][]={{1,0,0,0},
                      {1,1,1,1},
                      {1,0,0,0},
                      {1,0,0,0}};
        
        int k=3;

        PriorityQueue<Row> pq= new PriorityQueue<>();
        for(int i=0;i<army.length;i++){
            int n=0;
            for(int j=0;j<army[0].length;j++){
                if(army[i][j]==1){
                    n++;
                }
            }
            pq.add(new Row(n, i));
        }

        for(int i=0;i<k;i++){
            System.out.println("row"+pq.remove().idx);
        }
    }
}
