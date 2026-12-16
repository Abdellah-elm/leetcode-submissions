class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer , Integer> map = new HashMap<>();
        HashMap<Integer, List<Integer>> map2 = new HashMap<>();
  for(int i = 0 ; i<nums.length ; i++){

if(map.containsKey(nums[i])){

    map.put(nums[i], map.get(nums[i])+1);

}else{
    map.put(nums[i],1);


}



  }

for (int num : map.keySet()) {

    int freq = map.get(num);
if(!map2.containsKey(freq)){ 
map2.put(freq,new ArrayList<>());

}
    map2.get(freq).add(num);

}

int[] result = new int[k];
int j = 0;

for (int l = nums.length; l > 0; l--) {

    if (map2.containsKey(l)) {

        for (int num : map2.get(l)) {

            result[j++]=num;
            if(j==k){
                return result;
            }
             


        }
    }
}

return result;







 
    
    }
}