class Solution {
  static ArrayList<Integer> removeDuplicate(int arr[]) {
    // code here
    HashSet<Integer> set = new LinkedHashSet<>();
    ArrayList<Integer> ans = new ArrayList<>();
    for (int num : arr) {
      set.add(num);
    }
    for (int num : set) {
      ans.add(num);
    }
    return ans;
  }
}