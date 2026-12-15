class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int sum = 0;
        int front = k - 1;
        int back = n - 1;
        for(int i = 0; i <= front; i++) {
            sum += cardPoints[i];
        }
        int maxi = sum;
        while(front >= 0) {
            sum -= cardPoints[front--];
            sum += cardPoints[back--];
            maxi = Math.max(maxi, sum);
        }
        return maxi;
    }
}