class Solution {
    public int majorityElement(int[] nums) {

        // create a hashmap   
     HashMap < Integer , Integer > map = new HashMap<>();

     // do frequency counting loop for array 
     for(int i = 0; i < nums.length; i++){
        map.put(nums[i] , map.getOrDefault(nums[i] , 0) + 1);
     }
     // check majority element finding loop in hashmap 
     int majority = nums.length / 2;
     for(int key : map.keySet()){
        if(map.get(key) > majority){
            return key;
        }
     }
       return -1;

    }
}