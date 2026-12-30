class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;

        Map<String, Boolean> map = new HashMap<>();

        for(String s : arr){
            if(map.containsKey(s))
                map.put(s, true);
            else
                map.put(s, false);
        }

        for(String s : arr)
            if(!map.get(s))
                if(--k == 0)
                    return s;

        return "";
    }
}