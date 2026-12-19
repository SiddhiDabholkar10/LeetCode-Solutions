class Solution(object):
    def numRescueBoats(self, people, limit):
        """
        :type people: List[int]
        :type limit: int
        :rtype: int
        """
        list.sort(people)
        start = 0
        end = len(people)-1
        sum = 0
        boats = 0
        
        while(start<=end):
            if(people[start] + people[end] <= limit):
                start+=1
            end-=1
            boats +=1

        return boats
                 


        