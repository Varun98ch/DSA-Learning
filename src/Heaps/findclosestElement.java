package Heaps;

import java.util.*;

public class findclosestElement {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7};
        findclosestElement obj = new findclosestElement();
//        List<Integer> result = obj.find(arr, 4, 4);
//        System.out.println(result);

    }
//    public class Pair implements Comparable<Pair>{
//        int ele;
//        int diff;
//        Pair(int ele,int diff){
//            this.ele=ele;
//            this.diff=diff;
//        }
//        public int compareTo(Pair p){
//            if(this.diff==p.diff) {
//                return this.ele-p.ele;
//            }
//            return this.diff-p.diff;
//        }
//    }
//    public List<Integer> find(int[] arr,int x ,int k){
//        PriorityQueue<Pair> pq = new PriorityQueue<>(Collections.reverseOrder());
//        for(int ele:arr){
//            int diff=Math.abs(ele-x);
//            pq.add(new Pair(ele,diff));
//            if(pq.size()>k){
//                pq.remove();
//            }
//        }
//        List<Integer> res=new ArrayList<>();
//        while(pq.size()>0){
//            Pair p=pq.remove();
//            res.add(p.ele);
//        }
//        Collections.sort((res));
//        return res;
//    }
    public int[] topKFrequent(int[] arr,int k){
        Map<Integer,Integer> map = new HashMap<>();
        for(int ele:arr){
            if(map.containsKey(ele)){
                map.put(ele,map.get(ele)+1);
            }
            else map.put(ele,1);
        }
        PriorityQueue<Pair> pq=new PriorityQueue<>();
        for(int ele: map.keySet()){
            int freq=map.get(ele);
            pq.add(new Pair(ele,freq));
            if(pq.size()>k) pq.remove();
        }
        int[] ans= new int[k];
        for(int i=0;i<k;i++){
            Pair p=pq.remove();
            ans[i]=p.ele;
        }

        return ans;
    }
    class Pair implements Comparable<Pair>{
        int ele;
        int freq;
        Pair(int ele,int freq){
            this.ele=ele;
            this.freq=freq;
        }
        public int compareTo(Pair p){
            return this.freq-p.freq;
        }
    }
}











