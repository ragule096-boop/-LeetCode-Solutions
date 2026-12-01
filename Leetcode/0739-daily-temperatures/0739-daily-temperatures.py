class Solution:
    def dailyTemperatures(self, temperatures: List[int]) -> List[int]:
        result = [0] * len(temperatures)
        stack = []
        for index, temp in enumerate(temperatures):
            while stack and temp > stack[-1][0]:
                stackTemp, stackIndx = stack.pop()
                result[stackIndx] = (index - stackIndx)
            stack.append([temp, index])
        return result
        