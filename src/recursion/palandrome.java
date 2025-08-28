package recursion;

public class palandrome {
    public static void main(String[] args) {
        String name="godogh";
        int n=name.length();
       System.out.println( fucc(name,0));
    }
    static boolean fucc(String name,int i){
        if(i>=name.length()/2){
            return true;
        }
        if(name.charAt(i)!=name.charAt(name.length()-i-1)){
            return false;
        }
        return fucc(name,i+1);
    }
}
