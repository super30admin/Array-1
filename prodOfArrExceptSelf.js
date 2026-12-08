/**
 * @param {number[]} nums
 * @return {number[]}

 2,3,4,5
1,2,6,24
20,5,1
 */
var productExceptSelf = function(nums) {


    let product = 1;
    let result = [];
    result[0] = 1;
    // left pass
    for(let i=1;i<nums.length;i++) {
        product *= nums[i-1];
        result[i] = product;
    }
    product = 1;

    for(let i=nums.length-2;i>=0;i--) {
        product*=nums[i+1];
        result[i] = result[i] * product;
    }

    return result;
};