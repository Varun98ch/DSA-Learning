package Searching.linear;

//public class searchingstring {
//    public static void main(String[] args) {
//        String name="varun";
//        char target= 'u';
//        System.out.println(search(name,target));
//    }
//    static boolean search(String car,char target){
//        if(car.length()==0){
//            return false;
//        }
//        for(int i=0;i<car.length();i++){
//            if(target==car.charAt(i)){
//                return true;
//            }
//        }
//        return false;
//    }
//}


public class searchingstring {
    public static void main(String[] args){
        String name="varun";
        char target='k';
        System.out.println(search(name,target));
    }
    static boolean search(String gostr,char tofind){
        if(gostr.length()==0){
            return false;
        }
        for(int i=0;i<gostr.length();i++){
            if(tofind==gostr.charAt(i)){
                return true;
            }
        }
        return false;
    }
}
