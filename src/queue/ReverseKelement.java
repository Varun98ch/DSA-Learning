package queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class ReverseKelement {
    public static void main(String[] args) {
        Queue<Integer> q=new LinkedList<>();
        Stack<Integer> st=new Stack<>();
        int c=3;
        int n=c;
        q.add(1);
        q.add(2) ;
        q.add(3);
        q.add(4);
        q.add(5);
        while(c>0){
            st.push(q.remove());
            c--;
        }
        while(st.size()>0){
            q.add(st.pop());
        }
        int l=q.size()-n;
        while(l>0){
            q.add(q.remove());
            l--;
        }
        System.out.println(q);
    }
}
