class Solution(object):
    def shipWithinDays(self, weights, days):
        """
        :type weights: List[int]
        :type days: int
        :rtype: int
        """
        def countDays(boxCapacity):
            boxes = 1
            load = 0
            for i in range(len(weights)):
                if(weights[i]+load<=boxCapacity):
                    load+=weights[i]
                else:
                    boxes+=1
                    load = weights[i]
            return boxes

        low = max(weights)
        high = sum(weights)
        while(low<=high):
            mid = (low+high)//2
            daysTaken = countDays(mid)
            if(daysTaken > days):
                low = mid+1
            else:
                high = mid-1
        return low


        