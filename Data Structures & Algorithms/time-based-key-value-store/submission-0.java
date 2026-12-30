class TimeMap {

    HashMap<String, List<Pair<Integer, String>>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {

        map.putIfAbsent(key, new ArrayList<>());

        map.get(key).add(new Pair<>(timestamp, value));
    }

    public String get(String key, int timestamp) {

        if (!map.containsKey(key)) {
            return "";
        }

        List<Pair<Integer, String>> list = map.get(key);

        int start = 0;
        int end = list.size() - 1;

        String result = "";

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (list.get(mid).getKey() <= timestamp) {

                result = list.get(mid).getValue();

                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }

        return result;
    }
}