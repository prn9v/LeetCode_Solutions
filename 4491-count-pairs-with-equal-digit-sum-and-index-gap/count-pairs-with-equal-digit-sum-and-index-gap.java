
class Solution {
    public long countPairs(int[] arr, int d) {

        HashMap<Integer, Integer> map = new HashMap<>();
        long ans = 0;

        for (int i = d; i < arr.length; i++) {

            int num = arr[i - d];
            int sum = 0;

            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
            num = arr[i];
            sum = 0;

            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }

            ans += map.getOrDefault(sum, 0);
        }

        return ans;
    }
}
