package Stack;

import java.util.Stack;

public class The_Celebrity_problem {
    public static void main(String[] args) {
        int[][] m={{0,1,0},{0,0,0},{0,1,0}};
        Stack<Integer> st=new Stack<>();
        int n=m.length;
        for(int i=0;i<n;i++){
            st.push(i);
        }
        while(st.size()>1){
            int v1=st.pop();
            int v2=st.pop();
            if(m[v1][v2]==0) {
                st.push(v1);
            }else if(m[v2][v1]==0){
                st.push(v2);
            }
        }
        if(st.size()==0) {System.out.println("-1");}
        int potential=st.pop();
        for(int j=0;j<n;j++){
            if(m[potential][j]==0){
                System.out.println("-1");
            }
        }
        for(int i=0;i<n;i++){
            if(potential==i) continue;
            if(m[i][potential]==0){
                System.out.println("-1");
            }
        }
        System.out.println(potential);

    }
}
