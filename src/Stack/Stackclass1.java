package Stack;
import java.util.*;
public class Stackclass1 {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        System.out.println(st.isEmpty());
        System.out.println(st.size());
        System.out.println(st);
        st.push(4);
        System.out.println(st.size());
        System.out.println(st);
        st.push(45);
        System.out.println(st.size());
        System.out.println(st);
        st.push(21);
        System.out.println(st.isEmpty());
        System.out.println(st.size());
        System.out.println(st);
        System.out.println(st.peek());
    }
}
