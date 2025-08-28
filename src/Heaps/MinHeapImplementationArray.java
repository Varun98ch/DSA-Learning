package Heaps;


 class MinHeap{
     private int[] arr;
     private int size;
     MinHeap(int capacity){
         arr = new int[capacity];
         size=0;
     }
     public void add(int num) throws Exception{
         if(size==arr.length){
             throw new Exception("Heap is Full!");
         }
         arr[size++] = num;
         upheapify(size-1);   //size is increased in previous step so it will point to next index that;s why we do size-1 in next step so that it will point to the same index which we added recently so we can perform upheapify operation
     }
     public void upheapify(int idx){
         if(idx==0) return ;
         int parent = (idx-1)/2;
         if(arr[idx]<arr[parent]){
             swap(idx,parent);
             upheapify(parent);
         }
     }
     public void swap(int i,int j){
         int temp=arr[i];
         arr[i]=arr[j];
         arr[j]=temp;
     }
     public int size(){
         return size;
     }
     public int peek() throws Exception{
         if(size==0) throw new Exception("Heap is Empty!!");
         return arr[0];
     }
     public int remove() throws Exception{
         if(size==0) throw new Exception("Heap is Empty!!");
         int peek = arr[0];
         swap(0,size-1);
         size--;
         downHeapify(0);
         return peek;
     }
     public void downHeapify(int i){  //here given an index were the index is already a parent
        if(i>=size-1) return;
        int lc = 2*i + 1 , rc = 2*i +2;
        int minIdx = i;
        if(lc<size && arr[lc]<arr[minIdx]) minIdx = lc;
        if(rc<size && arr[rc]<arr[minIdx]) minIdx = rc;
        if(i==minIdx) return;
        swap(i,minIdx);
        downHeapify(minIdx);
     }
 }
public class MinHeapImplementationArray {
    public static void main(String[] args) throws Exception {
        MinHeap pq=new MinHeap(10);
//        System.out.println(pq.peek());
//         pq.add(1);
//         pq.add(6);
//         pq.add(2);
//         System.out.println(pq.size());
//         pq.add(0);
//         System.out.println(pq.size());
//         pq.add(-4);
//         System.out.println(pq.peek() + " " + pq.size());

///////////////////////////////
        //remove
        pq.add(10);
        pq.add(1);
        pq.add(6);
        System.out.println(pq.peek());
        System.out.println(pq.remove());
        System.out.println(pq.peek());

    }
}
