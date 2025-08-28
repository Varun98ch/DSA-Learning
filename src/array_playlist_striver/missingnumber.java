package array_playlist_striver;

import java.util.HashSet;
import java.util.stream.StreamSupport;
import java.util.HashMap;

public class missingnumber {
    public static void main(String[] args) {
        int[] arr={3,0,1,5,4};
        //System.out.println(missing(arr));
        //System.out.println(hashff(arr));
        //System.out.println(hashmaap(arr));
        System.out.println(xors(arr));
    }
//    static int missing(int[] arr){
//        int n=arr.length;
//        for(int i=0;i<=n;i++){
//            int flag=0;
//            for(int j=0;j<n;j++){
//                if(i==arr[j]){
//                    flag=1;
//                    break;
//                }
//            }
//            if(flag==0){
//                return i;
//            }
//        }
//        return -1;
//    }

//    static int hashff(int[] arr){
//        int n= arr.length;
//        HashSet<Integer> Set = new HashSet<>();
//        for(int i=0 ; i<n ; i++){
//            Set.add(arr[i]);
//        }
//        for(int i=0;i<n;i++){
//            if(!Set.contains(i)){
//                return i;
//            }
//        }
//        return -1;
//    }

//    static int hashmaap(int[] arr){
//        int n=arr.length;
//        HashMap<Integer,Boolean> map=new HashMap<>();
//        for(int i=0;i<n;i++){
//            map.put(arr[i],true);
//        }
//        for(int i=0;i<n;i++){
//            if(!map.containsKey(i)){
//                return i;
//            }
//        }
//        return -1;
//    }

    //one solution is we can take sum of all element from range o to n and also take sum of arr elements the subtract the elements as sum -s2;

    static int xors(int[] arr){
        int n=arr.length;
        int XOR1=0;
        for(int i=0;i<=n;i++){
            XOR1=XOR1^i;
        }
        int XOR2=0;
        for(int i=0;i<n;i++){
            XOR2=XOR2^arr[i];
        }
        return XOR1^XOR2;
    }
}










