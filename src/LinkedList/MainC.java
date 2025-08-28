package LinkedList;

public class MainC {
    public static void main(String[] args) {
        CLL list=new CLL();
        list.insert(23);
        list.insert(34);
        list.insert(99);
        list.insert(96);
        list.insert(66);
        list.display();
        list.delte(96);
        list.display();
    }
}
