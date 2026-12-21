class Solution {
    public boolean reorderedPowerOf2(int n) {
        char[] arr = String.valueOf(n).toCharArray();
        Arrays.sort(arr);
        for (int i = 0; i < 31; i++) {
            int power = 1 << i;
            char[] temp = String.valueOf(power).toCharArray();
            Arrays.sort(temp);
            if (Arrays.equals(arr, temp)) {
                return true;
            }
        }
        return false;
    }
}