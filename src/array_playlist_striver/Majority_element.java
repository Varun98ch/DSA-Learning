package array_playlist_striver;

//public class Majority_element {
//    public int majorityElement(int[] nums) {
//        int n=nums.length;
//        for(int i=0;i<n;i++){
//            int c=0;
//            for(int j=0;j<n;j++){
//                if(nums[i]==nums[j]){
//                    c++;
//                }
//            }
//            if(c>n/2){
//                return nums[i];
//            }
//        }
//        return -1;
//    }
//}


//class Solution {
//    public int majorityElement(int[] nums) {
//        Map<Integer,Integer> map=new HashMap<>();
//        //mpp.get(v[i]) retrieves the value (the count) associated with the key v[i].
//        int n=nums.length;
//        for(int i=0;i<n;i++){
//            if(map.containsKey(nums[i])){
//                map.put(nums[i],map.get(nums[i])+1);
//            }else{
//                map.put(nums[i],1);
//            }
//        }
//        //entrySet() is a method of the HashMap class that returns a set of all the key-value pairs (entries) in the map.
////This set contains elements of type Map.Entry<K, V>, where K is the type of keys and V is the type of values in the map. In this case, both the key and value are Integer.
//        for(Map.Entry<Integer,Integer> it : map.entrySet()){
//            if(it.getValue()>n/2){
//                return it.getKey();
//            }
//        }
//        return -1;
//    }
//}
