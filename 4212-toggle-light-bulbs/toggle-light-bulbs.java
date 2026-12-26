class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer> tSet = new TreeSet<>();

        for(int bulb : bulbs){
            if(tSet.contains(bulb))
                tSet.remove(bulb);
            else
                tSet.add(bulb);
        }



        return new ArrayList<>(tSet);
    }
}