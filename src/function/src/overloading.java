package function.src;

public class overloading {
    public static void main(String[] args) {
        fun(4354);
        fun("avbnfvfv");
        int ans = sum(2,34);
        System.out.println(ans);
    }
    static void fun(int a){
        System.out.println(a);
    }
    static void fun(String name){
        System.out.println(name);
    }
    static int sum(int a, int b){
        return a + b;
    }
}
