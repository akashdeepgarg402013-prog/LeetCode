class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {

        Set<Integer> a = new HashSet<>();
        for (int i=0;i<nums1.length;i++){
            a.add(nums1[i]);
        }

        Set<Integer> b = new HashSet<>();
        for (int j=0;j<nums2.length;j++){
            if (a.contains(nums2[j])){
                b.add(nums2[j]);
            }
        }

        int[] c = new int[b.size()];
        int m=0;
        for (int k : b){
            c[m++] = k;
        }

        return c;
    }
}