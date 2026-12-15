class Solution {
    public int majorityElement(int[] nums) {

        int candidate = 0;
        int count = 0;
for(int l : nums){

if(count==0){

    candidate=l;
}




count += (l == candidate) ? 1 : -1;



}
        return candidate;
    }
}