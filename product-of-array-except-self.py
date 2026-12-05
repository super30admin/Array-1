class Solution:
    def productExceptSelf(self, nums: list[int]) -> list[int]:
        rp=1
        n=len(nums)
        result=[0]*n
        result[0]=1
        #left pass
        for i in range(1, n):
            rp=rp*nums[i-1]
            result[i]=rp
        rp=1
        #right pass
        for i in range(n-2,-1,-1):
            rp=rp*nums[i+1]
            result[i]=result[i]*rp
        return result



        