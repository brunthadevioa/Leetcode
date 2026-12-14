class Solution {
    public int maxVowels(String s, int k) {

           int count = 0;
        int max = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            // Pudhu letter vowel-aa irundha count-a koottu
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }

            // Window size k-va thaandina, pazhaya letter-a kazhichu vidu
            if (i >= k) {
                char old = s.charAt(i - k);
                if (old == 'a' || old == 'e' || old == 'i' || old == 'o' || old == 'u') {
                    count--;
                }
            }

            // Maximum value-va save pannu
            if (count > max) {
                max = count;
            }
        }

        return max;
    }
}