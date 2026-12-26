class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] freq = new boolean[101];

        for (int bulb : bulbs){
            freq[bulb] = !freq[bulb];
        }

        List<Integer> result = new ArrayList<>();

        for (int i = 0;i < 101;i++){
            boolean flag = freq[i];
            if (flag) result.add(i);
        }

        return result;
    }
}