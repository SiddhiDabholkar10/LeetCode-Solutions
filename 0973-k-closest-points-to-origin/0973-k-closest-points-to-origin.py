import heapq
class Solution(object):
    def kClosest(self, points, k):
        """
        :type points: List[List[int]]
        :type k: int
        :rtype: List[List[int]]
        """
        heap = []
        for i in range (len(points)):
            x = points[i][0]
            y = points[i][1]
            dist = x*x + y*y
            if(len(heap)<k):
                heapq.heappush(heap, (-dist,i))
            elif (dist < -heap[0][0]):
                heapq.heappushpop(heap,(-dist,i))
        result = []
        while heap:
            index = heapq.heappop(heap)[1]
            result.append(points[index])
        return result

        