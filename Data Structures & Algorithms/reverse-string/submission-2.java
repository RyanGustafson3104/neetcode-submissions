class Solution {
    public void reverseString(char[] s) {
        int low = 0;

        while(low < s.length / 2){
            int high = s.length - 1 - low;
            char temp = s[low];
            s[low] = s[high];
            s[high] = temp;
            low++;
        }

    }
}

