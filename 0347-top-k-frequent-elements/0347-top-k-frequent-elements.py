import heapq
class Solution(object):
    def topKFrequent(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: List[int]
        """
        freq_map = {}
        for num in nums:
            freq_map[num] = freq_map.get(num, 0) + 1
        min_heap = []
        for num, freq in freq_map.items():
            if len(min_heap) < k:
                heapq.heappush(min_heap, (freq,num))
            elif freq > min_heap[0][0] :
                heapq.heapreplace(min_heap, (freq,num))
        result = [num for freq, num in min_heap]
        return result
