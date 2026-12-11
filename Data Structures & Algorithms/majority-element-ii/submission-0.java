class Solution {
    public List<Integer> majorityElement(int[] arr) {
        List<Integer> ans = new ArrayList<>();
        int el1 = -1;
        int el2 = -1;
        int cnt1 = 0;
        int cnt2 = 0;

        for (int i = 0; i < arr.length; i++) {
            if (cnt1 == 0 && el2 != arr[i]) {
                cnt1 = 1;
                el1 = arr[i];
            } else if (cnt2 == 0 && el1 != arr[i]) {
                cnt2 = 1;
                el2 = arr[i];
            } else if (el1 == arr[i])
                cnt1++;
            else if (el2 == arr[i])
                cnt2++;
            else {
                cnt1--;
                cnt2--;
            }
        }

        cnt1 = 0;
        cnt2 = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == el1)
                cnt1++;
            if (arr[i] == el2)
                cnt2++;
        }
        if (cnt1 > arr.length / 3) {
            ans.add(el1);
        }

        if (cnt2 > arr.length / 3 && el1 != el2) {
            ans.add(el2);
        }

        return ans;
    }
}