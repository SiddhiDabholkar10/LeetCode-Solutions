class Solution(object):
    def countEqualOrLess(self, matrix, target):
        n = len(matrix)
        count = 0
        row = n-1
        col = 0
        while(row>=0 and col<n):
            if(matrix[row][col] <= target):
                count += row + 1;
                col +=1
            else:
                row -=1
        return count


    def kthSmallest(self, matrix, k):
        """
        :type matrix: List[List[int]]
        :type k: int
        :rtype: int
        """

        
        n = len(matrix)
        left = matrix[0][0]
        right = matrix[n-1][n-1]
        while(left<=right):
            mid = (left+right)//2
            count = self.countEqualOrLess(matrix,mid)
            if(count >= k):
                right = mid -1 
            else:
                left = mid + 1
        return left
