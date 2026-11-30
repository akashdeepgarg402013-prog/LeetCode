class Solution {
    public int maxDistinct(String s) {

        List<Character> a = new ArrayList<>();

        for (int i=0;i<s.length();i++){
            if (!a.contains(s.charAt(i))){
                a.add(s.charAt(i));
            }
        }
        return a.size();
    }
}