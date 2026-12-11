class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String , Integer> a = new HashMap<>();

        for (String i : arr){
            a.put(i,a.getOrDefault(i,0) + 1);
        }
        for (String i : arr){
            if (a.get(i)==1){
                k--;
                if (k==0){
                    return i;
                }
            }
        }
        return "";
    }
}