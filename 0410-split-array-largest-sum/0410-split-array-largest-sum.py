class Solution(object):
    def count(self,nums, allowed):
        piece = 1
        countSum = 0
        for i in range(0,len(nums)):
            if(countSum + nums[i] <= allowed):
                countSum += nums[i]
            else:
                piece+=1
                countSum = nums[i]

        return piece

    def splitArray(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        low = max(nums)
        high = sum(nums)
        if(k>len(nums)):
            return -1
        while(low<=high):
            mid = (low+high)//2
            possible_k = self.count(nums, mid)
            if(possible_k > k):
                low = mid+1
            else:
                high = mid-1
        return low
        