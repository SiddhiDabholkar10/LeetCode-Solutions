import heapq
class Solution(object):
    def topKFrequent(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: List[int]
        """
        freqMap = {}
        for num in nums:
            freqMap[num] = freqMap.get(num,0) + 1
        minHeap = []
        for num, freq in freqMap.items():
            if(len(minHeap) < k):
                heapq.heappush(minHeap,(freq,num))
            elif (freq, num) > minHeap[0]:
                heapq.heapreplace(minHeap,(freq,num))
        
        result = []
        while minHeap:
            result.append(heapq.heappop(minHeap)[1])

        return result[::-1]
