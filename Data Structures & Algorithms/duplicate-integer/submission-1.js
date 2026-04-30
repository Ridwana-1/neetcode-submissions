class Solution {
    /**
     * @param {number[]} nums
     * @return {boolean}
     */
    hasDuplicate(nums) {
       
       let  duplicate = [];
        for(let i = 0; i<nums.length;i++){ // iterating through nums array
            nums.sort();
            if(nums[i]===nums[i-1]){ //  checking to see if the number before and afer are same 
               duplicate.push(nums[i]);
               return true;

          }

        }
        
        return false;

    }

}
 