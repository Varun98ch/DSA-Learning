package Heaps;

//public class MedianfromDatastream {
//}
//class MedianFinder {
//    List<Integer> arr=new ArrayList<>();
//    public MedianFinder() {
//
//    }
//
//    public void addNum(int num) {
//        arr.add(num);
//    }
//
//    public double findMedian() {
//        Collections.sort(arr);
//        int n=arr.size();
//        if(n%2!=0) return arr.get(n/2);
//        else return (arr.get(n/2)+arr.get((n/2)-1))/2.0;
//    }
//}  ///BUT IT IS DOING TIME LIMIT EXCEEDED


//class MedianFinder {
//    List<Integer> arr=new ArrayList<>();
//    public MedianFinder() {
//
//    }
//    public void swap(int i,int j){
//        int temp=arr.get(i);
//        arr.set(i,arr.get(j));
//        arr.set(j,temp);
//    }
//
//    public void addNum(int num) {
//        arr.add(num);
//        int i=arr.size()-1;
//        while(i>0){
//            if(arr.get(i)<arr.get(i-1)){
//                swap(i,i-1);
//                i--;
//            }else{
//                break;
//            }
//        }
//    }
//    public double findMedian() {
//        int n=arr.size();
//        if(n%2!=0) return arr.get(n/2);
//        else return (arr.get(n/2)+arr.get((n/2)-1))/2.0;
//    }
//}//IT IS USING INSERTION SORT AND ALSO GIVE TLE


//class MedianFinder {
//    PriorityQueue<Integer> minHeap=new PriorityQueue<>();
//    PriorityQueue<Integer> maxHeap=new PriorityQueue<>(Collections.reverseOrder());
//    public MedianFinder() {
//
//    }
//
//    public void addNum(int num) {
//        if(maxHeap.size()==0) maxHeap.add(num);
//        else{
//            if(num<maxHeap.peek()) maxHeap.add(num);
//            else minHeap.add(num);
//        }
//        //Balancing
//        if(maxHeap.size()==minHeap.size()+2){
//            int top=maxHeap.remove();
//            minHeap.add(top);
//        }
//        if(minHeap.size()==maxHeap.size()+2){
//            int top=minHeap.remove();
//            maxHeap.add(top);
//        }
//
//    }
//
//    public double findMedian() {
//        if(maxHeap.size()==minHeap.size()){
//            return (maxHeap.peek()+minHeap.peek())/2.0;
//        }else if(maxHeap.size()>minHeap.size()){
//            return maxHeap.peek();
//        }else{
//            return minHeap.peek();
//        }
//    }
//}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */