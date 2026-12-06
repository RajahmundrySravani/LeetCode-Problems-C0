class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        Arrays.sort(prices);
        Arrays.sort(discounts);
        rev(prices);
        rev(discounts);
        int i = 0;
        int n = prices.length;
        int m = discounts.length;
        double sum = 0;
        while(i < n && i < m) {
            double cost = (prices[i] * (100 - discounts[i])) / 100.0;
            sum += cost;
            i++;
        }
        while(i < n) {
            sum += prices[i];
            i++;
        }
        // while(i < n) {
        //     sum += discounts[i];
        //     i++;
        // }
        return sum;
        
    }
    public static void rev(int[] a) {
        int left = 0;
        int right = a.length - 1;
        while(left <= right) {
            int t = a[left];
            a[left] = a[right];
            a[right] = t;
            left++;
            right--;
        }
        
    }
}