class Solution {
    public int trap(int[] height) {
int[] maxLeft = new int[height.length];
int[] maxright = new int[height.length];
int p = 0;
int q =0;
for (int i = 0; i < height.length; i++) {
    p = Math.max(p, height[i]);
    maxLeft[i] = p;
}
for(int i = height.length-1 ; i>=0;i--){

    q = Math.max(q, height[i]);
    maxright[i] = q;

}
int total = 0;

for (int i = 0; i < height.length; i++) {
total+=Math.min(maxright[i],maxLeft[i])-height[i];

}

return total;
    }
}     