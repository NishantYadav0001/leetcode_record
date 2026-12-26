class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean [] toggle = new boolean[101];

        for(int bulb : bulbs){
            toggle[bulb] = (toggle[bulb] == true) ? false : true;
        }

        List<Integer> result = new ArrayList<>();

        for(int i = 1;i<101;i++){
            if(toggle[i]) result.add(i);
        }

        return result;
    }
}