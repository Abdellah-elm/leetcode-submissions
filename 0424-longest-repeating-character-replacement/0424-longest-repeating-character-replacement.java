class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();
        int max = 0;
        int max2 = 0;
        int l = 0;
        for (int r = 0; r < s.length(); r++) {

            char c = s.charAt(r);

            // 1. Ajouter c au HashMap
            if (!map.containsKey(c)) {
                map.put(c, 1);

            } else {

                map.put(c, map.get(c) + 1);

            }
            // 2. Actualiser max2
            max2 = Math.max(max2, map.get(c));
       
            while (r - l + 1 - max2 > k) {
     char y = s.charAt(l);
                // 3. Décrémenter la fréquence de s.charAt(l)
                if (map.containsKey(y)) {
                    map.put(y, map.get(y) - 1);

                }
                if (map.get(y) == 0) {
                    map.remove(y);
                }
                l++;
            }

            max = Math.max(max, r - l + 1);
        }
    
    return max;
    }
}