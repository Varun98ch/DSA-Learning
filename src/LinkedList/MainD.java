package LinkedList;

public class MainD {
    public static void main(String[] args) {
        DLL list=new DLL();
        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(8);
        list.insertFirst(17);
        list.insertFirst(99);
        list.insertLast(109);
        list.insert(17,777);
        list.display_rev();
        list.Firstdelete();
        list.display_rev();
        list.Lastdelete();
        list.display_rev();
        list.delete(1);
        list.display_rev();
    }
}
