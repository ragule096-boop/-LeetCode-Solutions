class Solution:
    def canCompleteCircuit(self, gas: List[int], cost: List[int]) -> int:
        if sum(gas) < sum(cost):
            return -1
        result = 0
        start_pos = 0
        for i in range(len(gas)):
            result += gas[i] - cost[i]
            if result < 0:
                result = 0
                start_pos = i + 1
        return start_pos


        