class Solution {
    /**
     * @param {string} s
     * @return {boolean}
     */
    isValid(s) {
        let dict = new Map();
        dict.set(')', '(');
        dict.set('}', '{');
        dict.set(']', '[');

        let stack = [];

        for(let i = 0; i < s.length; i++){
            stack.push(s[i]);
            if(stack.at(-1) === ')' || stack.at(-1) === '}' || stack.at(-1) === ']'){
                const poppedChar = stack.pop();
                if(stack.length === 0 || stack.pop() !== dict.get(poppedChar)){ return false; }

            }
        }

        return stack.length === 0;
    }
}
