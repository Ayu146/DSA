class Solution {
    public boolean isSubsequence(String s, String t) {

        char[] arr1 = s.toCharArray();
        char[] arr2 = t.toCharArray();

        int j = 0;

        for (int i = 0; i < arr1.length; i++) {

            for (; j < arr2.length; j++) {

                if (arr1[i] == arr2[j]) {
                    j++;
                    break;
                }
            }

            if (j > arr2.length || (j == arr2.length &&
                (i < arr1.length - 1 || arr1[i] != arr2[j - 1]))) {
                return false;
            }
        }

        return true;
    }
}