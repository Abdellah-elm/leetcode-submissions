class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
Arrays.sort(nums);
List<List<Integer>> resultat = new ArrayList<>();
for(int i =0;i<nums.length - 2 ;i++){
int L=i+1;
int R=nums.length -1;

if (i > 0 && nums[i] == nums[i - 1]) {
    continue;
}
while(L<R){
int sum = nums[i] + nums[L] + nums[R];
if (sum > 0) {
    R--;
} else if (sum < 0) {
    L++;
} else {
    resultat.add(Arrays.asList(nums[i], nums[L], nums[R]));

    L++;
    R--;

while (L < R && nums[L] == nums[L - 1]) {
        L++;
    }


    while (L < R && nums[R] == nums[R + 1]) {
        R--;
    }
}
}
}
return resultat;






    }
}