package recursion_playlist_kk.Level1Ques;

public class steps {
    public static void main(String[] args) {
        System.out.println(steps(14));
    }
    static int steps(int num){
        return helper(num,0);
    }
    static int helper(int num,int count){
        if(num==0){
            return count;
        }

        if(num%2==0){
            return helper(num/2,count+1);
        }
        return helper(num-1,count+1);
    }
}
