class RandomizedSet {
    ArrayList<Integer> list;
    HashMap<Integer, Integer> map;
    Random random;
    public RandomizedSet() {
        list = new ArrayList<>();
        map = new HashMap<>();
        random = new Random();
    }
    public boolean insert(int val) {
        if (map.containsKey(val))
            return false;
        list.add(val);
        map.put(val, list.size() - 1);
        return true;
    }

    public boolean remove(int val) {
        if (!map.containsKey(val)) {
            return false;
        }

        int actualInd = map.get(val);

        int lastIndex = list.size() - 1;

        int lastElement = list.get(lastIndex);

        // Move last element to the removed element's position
        list.set(actualIndex, lastElement);

        // Update last element's index
        map.put(lastElement, actualIndex);

        // Remove last element
        list.remove(lastIndex);

        // Remove deleted value from HashMap
        map.remove(val);

        return true;
    }

    public int getRandom() {

        int index = random.nextInt(list.size());

        return list.get(index);
    }
}