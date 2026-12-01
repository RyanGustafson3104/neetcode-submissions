class Solution {
    /**
     * @param {string[]} strs
     * @return {string}
     */
    longestCommonPrefix(strs) {
        let out = strs[0];

        for(let i = 1; i < strs.length; i++){
            let currLen = Math.min(out.length, strs[i].length);

            while(currLen >= 0 && out.slice(0, currLen) !== strs[i].slice(0, currLen)){
                currLen--;
            }

            out = out.slice(0, currLen);
        }

        return out;
    }
}
