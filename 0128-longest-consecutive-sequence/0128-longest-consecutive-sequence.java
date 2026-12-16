class Solution {
    public int longestConsecutive(int[] nums) {
        
Set<Integer> set = new HashSet<>();

for(int num : nums){
set.add(num);
}

int max=0;

for(int c : set){

if(!set.contains(c-1)){
int cc = c ;
int l =1;
while(set.contains(cc+1)){
l++;
cc++;
}

if(max<l)max=l;
}


}

return max ;

    }
}