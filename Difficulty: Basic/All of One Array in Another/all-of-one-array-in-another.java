
class Solution {
  public boolean isArrayPresent(int a[], int b[]) {
      HashMap<Integer,Integer> checkSubset1=new HashMap<>();
      HashMap<Integer,Integer> checkSubset2=new HashMap<>();
        boolean status=true;
    for (int num : b) {
      checkSubset1.put(num,checkSubset1.getOrDefault(num,0)+1);
    }
    for (int num : a) {
     checkSubset2.put(num,checkSubset2.getOrDefault(num,0)+1);
    }
    for(int num: b){
        if(checkSubset2.get(num)==null || checkSubset1.get(num)>checkSubset2.get(num)){
            status=false;
            break;
        }
       
    }
    return status;
  }
}
