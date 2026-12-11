class Solution {
    public int majorityElement(int[] arr) {
        int el = -1;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (count == 0) {
                el = arr[i];
                count = 1;
            } else if (arr[i] == el) {
                count++;
            } else {
                count--;
            }
        }
        count = 0;
        for (int i = 0; i < arr.length; i++)
            if (el == arr[i])
                count++;
        if (count > arr.length / 2)
            return el;
        return -1;
    }
}