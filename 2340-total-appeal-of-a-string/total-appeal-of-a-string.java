class Solution {
    public long appealSum(String s) {
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long total = 0;
        long curr = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            curr += i - lastSeen[c];
            total += curr;
            lastSeen[c] = i;
        }

        return total;
    }
}