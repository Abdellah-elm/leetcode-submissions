class Solution {
    public boolean checkInclusion(String s1, String s2) {
int n = s1.length();
int m = s2.length();

if (n > m) return false;
int[] count = new int[26];
int[] count2 = new int[26];

for (int i = 0; i < n; i++) {
    count[s1.charAt(i) - 'a']++;
    count2[s2.charAt(i) - 'a']++;
}

if (Arrays.equals(count, count2)) return true;

for (int r = n; r < m; r++) {


count2[s2.charAt(r) - 'a']++;

count2[s2.charAt(r-n) - 'a']--;
    if (Arrays.equals(count, count2)) return true;
}

return false;
    }
}