class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        
Set <Integer> set = new HashSet<>();

for(int i = 0 ; i< nums1.length ; i++){
    
set.add(nums1[i]);
}


Set <Integer> set2 = new HashSet<>();
for(int i = 0 ; i< nums2.length ; i++){
    
if(set.contains(nums2[i])){
set2.add(nums2[i]);
}
}

int j = 0;
int [] tab  = new int[set2.size()];


for(int l : set2){

tab[j++]=l;

}

return tab;






    }
}