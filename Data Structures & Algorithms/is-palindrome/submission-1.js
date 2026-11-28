class Solution {
    /**
     * @param {string} s
     * @return {boolean}
     */
    isPalindrome(s) {
        s = s.toLowerCase();
        let left = 0;
        let right = s.length - 1;
        const pattern = /[a-z0-9]/;
        while(left < right){
            if(!pattern.test(s.charAt(left))){
                left++;
            }
            else if(!pattern.test(s.charAt(right))){
                right--;
            }
            else{
                if(s.charAt(left) !== s.charAt(right)){
                    return false;
                }
                left++;
                right--;
            }
        }

        return true;
    }
}
