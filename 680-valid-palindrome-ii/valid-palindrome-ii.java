class Solution {
    public boolean validPalindrome(String s) {
        char[] c = s.toCharArray();

        int i = 0; 
        int j = s.length()-1;
        int delCount = 0;

        while ( i < j && delCount <= 1 ){
            if (c[i] == c[j]){
                i++;
                --j;
                continue;
            }
            else{
                if (delCount == 1) {
                    return false;               // second mismatch, no deletions left
                }

                if (c[i + 1] == c[j] && isPal(c, i + 1, j)) {
                    i++;                        // skip left
                    delCount++;
                    continue;
                } 
                else if (c[i] == c[j - 1]) {
                    --j;                        // skip right
                    delCount++;
                    continue;
                }
                return false;
            }
        }    

        return delCount <= 1;
    }

    private boolean isPal(char[] c, int i, int j) {
        while (i < j) {
            if (c[i] != c[j]) return false;
            i++;
            j--;
        }
        return true;
    }
}