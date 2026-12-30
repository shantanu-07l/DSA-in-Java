class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(int i=0;i<arr.length;i++){

            if( map.containsKey(arr[i]) && map.get(arr[i]) ==1){
                k--;
                if(k==0){
                    return arr[i];
                }
                map.remove(arr[i]);
            }
        }
        return "";

    }
}