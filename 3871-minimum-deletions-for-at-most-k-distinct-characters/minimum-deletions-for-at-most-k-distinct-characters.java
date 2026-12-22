class Solution {
    public static int minDeletion(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);
        int count = 0;
        while (list.size() > k) {
            count += list.get(0);
            list.remove(0);
        }

        return count;
        
    }
}