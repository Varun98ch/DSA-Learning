package PiyushSirClass;

public class MyArrayList {
    Integer arr[];
    int size;
    int capacity;
    public MyArrayList(){
        size=0;
        capacity=10;
        arr=new Integer[capacity];
    }
    public MyArrayList(int capacity){
        size=0;
        this.capacity=capacity;
        arr = new Integer[capacity];
    }
    public void add(Integer ele){
        arr[size]=ele;
        size++;
    }

    public int get(int index){
        return arr[index];
    }

    public int remove(){
        size--;
        int res=arr[size];
        return res;
    }
    public void display(){
        for (int idx = 0; idx < size; idx++) {
            System.out.println(arr[idx]);

        }
    }

    public static void main(String[] args) {

    }

}
