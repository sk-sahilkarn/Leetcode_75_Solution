class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();

        for(int i=0; i<n1; i++){
            set1.add(nums1[i]);
        }
        for(int i=0; i<n2; i++){
            set2.add(nums2[i]);
        }
        for(int i=0; i<n2; i++){
            if(set1.contains(nums2[i])){
                set1.remove(nums2[i]);
                set2.remove(nums2[i]);
            }
        }

        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> list1 = new ArrayList<>(set1);
        List<Integer> list2 = new ArrayList<>(set2);

        answer.add(list1);
        answer.add(list2);

   return answer;
    }
}
