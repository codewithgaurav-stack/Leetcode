class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        
        // If s1 is longer than s2, s2 cannot contain a permutation of s1
        if (n1 > n2) return false;

        int[] s1Freq = new int[26];
        int[] windowFreq = new int[26];

        // Populate frequency arrays for s1 and the first window of s2
        for (int i = 0; i < n1; i++) {
            s1Freq[s1.charAt(i) - 'a']++;
            windowFreq[s2.charAt(i) - 'a']++;
        }

        // Count how many characters (out of 26) currently have matching frequencies
        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (s1Freq[i] == windowFreq[i]) {
                matches++;
            }
        }

        // Slide the window across s2
        int left = 0;
        for (int right = n1; right < n2; right++) {
            // If all 26 character frequencies match, we found a permutation
            if (matches == 26) return true;

            // 1. Add the new character on the right into the window
            int rightChar = s2.charAt(right) - 'a';
            windowFreq[rightChar]++;
            if (windowFreq[rightChar] == s1Freq[rightChar]) {
                matches++;
            } else if (windowFreq[rightChar] == s1Freq[rightChar] + 1) {
                // They were equal before incrementing, so we lost a match
                matches--;
            }

            // 2. Remove the old character on the left from the window
            int leftChar = s2.charAt(left) - 'a';
            windowFreq[leftChar]--;
            if (windowFreq[leftChar] == s1Freq[leftChar]) {
                matches++;
            } else if (windowFreq[leftChar] == s1Freq[leftChar] - 1) {
                // They were equal before decrementing, so we lost a match
                matches--;
            }
            
            left++;
        }

        // Check the final window
        return matches == 26;
    }
}
