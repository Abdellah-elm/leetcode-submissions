class Solution {
    public int lengthOfLongestSubstring(String s) {

Set<Character> set = new HashSet<>();
int L = 0;
int max = 0;

for (int R = 0; R < s.length(); R++) {

    char c = s.charAt(R);

while(set.contains(c)){
     set.remove(s.charAt(L));
     L++;
   
}
set.add(c);
max = Math.max(max, R - L + 1);
    }
return max;
}
}