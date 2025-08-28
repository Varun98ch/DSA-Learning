package Heaps;

import kotlin.Triple;

import java.util.*;

public class nearlySorted {
    public static void main(String[] args) {
        int[] arr={6,5,3,2,8,10,9};
        int k=3;
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        List<Integer> ans=new ArrayList<>();
        for(int ele:arr){
            pq.add(ele);
            if(pq.size()>k) ans.add(pq.remove());
        }
        while(pq.size()>0){
            ans.add(pq.remove());
        }
        System.out.println(ans);
    }
    public class Triplet implements Comparable<Triplet> {
        int d;
        int x;
        int y;
        Triplet(int d,int x,int y){
            this.d=d;
            this.x=x;
            this.y=y;
        }
        public int compareTo(Triplet t){
            return this.d - t.d;
        }
    }
    public int[][] kClosest(int[][] point,int k){
        //MaxHeap
        PriorityQueue<Triplet> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<point.length;i++){
            int x=point[i][0] ;  int y=point[i][1];
            int d= x*x + y*y;
            pq.add(new Triplet(d,x,y));
            if(pq.size()>k) pq.remove();
        }
        int[][] ans = new int[k][2];
        for(int i=0;i<k;i++){
            Triplet t=pq.remove();
            ans[i][0] =t.x;
            ans[i][1]=t.y;
        }
        return ans;
    }

}
