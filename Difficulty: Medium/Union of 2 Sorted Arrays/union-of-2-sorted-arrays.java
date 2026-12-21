class Solution {
  public static ArrayList<Integer> findUnion(int a[], int b[]) {
    // code here
    int n1 = a.length;
    int n2 = b.length;
    ArrayList<Integer> set = new ArrayList<>();
    int indexNum1 = 0;
    int indexNum2 = 0;

    while (indexNum1 < n1 && indexNum2 < n2) {
      if (a[indexNum1] < b[indexNum2]) {
        if (set.isEmpty() || a[indexNum1] != set.get(set.size() - 1)) {
          set.add(a[indexNum1]);
        }
        indexNum1++;
      } else if (b[indexNum2] < a[indexNum1]) {
        if (set.isEmpty() || b[indexNum2] != set.get(set.size() - 1)) {
          set.add(b[indexNum2]);
        }
        indexNum2++;
      } else {
        if (set.isEmpty() || a[indexNum1] != set.get(set.size() - 1)) {
          set.add(a[indexNum1]);
        }
        indexNum1++;
        indexNum2++;
      }
    }
    while (indexNum1 < n1) {
      if (set.isEmpty() || a[indexNum1] != set.get(set.size() - 1)) {
        set.add(a[indexNum1]);
      }
      indexNum1++;
    }
    while (indexNum2 < n2) {
      if (set.isEmpty() || b[indexNum2] != set.get(set.size() - 1)) {
        set.add(b[indexNum2]);
      }
      indexNum2++;
    }
  
    return set;
  }
}
