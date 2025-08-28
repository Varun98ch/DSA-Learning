package Stack;
import java.util.*;
public class insertioninstack {
    public static void main(String[] args){
        Stack<Integer> st=new Stack<>();
        st.push(4);
        st.push(5);
        st.push(7);
        st.push(3);
        st.push(9);
        System.out.println(st);
        int indx=2;
        int x=98;
        Stack<Integer> rt=new Stack<>();
        while(st.size()>indx){
            int j=st.peek();
            rt.push(j);
            st.pop();
        }
        st.push(x);
        while(rt.size()>0){
            int k=rt.peek();
            st.push(k);
            rt.pop();
        }
        System.out.println(st);
    }
}
