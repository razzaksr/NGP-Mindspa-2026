import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Random;
class RandomizedCollection {
    ArrayList<Integer> store;
    HashMap<Integer,HashSet<Integer>> track;
    Random random;
    public RandomizedCollection() {
        store = new ArrayList<Integer>();
        track = new HashMap<Integer,HashSet<Integer>>();
        random = new Random();
    }
    public boolean insert(int val) {
        boolean isNot = !track.containsKey(val);
        track.putIfAbsent(val,new HashSet<Integer>());
        store.add(val);
        track.get(val).add(store.size()-1);
        return isNot;
    }
    public boolean remove(int val) {
        if(!track.containsKey(val)) return false;
        int aIndex = track.get(val).iterator().next();
        int lIndex = store.size()-1;
        int lElement = store.get(lIndex);
        track.get(val).remove(aIndex);
        if(aIndex!=lIndex){
            store.set(aIndex,lElement);
            track.get(lElement).remove(lIndex);
            track.get(lElement).add(aIndex);
        }
        store.remove(lIndex);
        if(track.get(val).isEmpty()) track.remove(val);
        return true;
    }
    
    public int getRandom() {
        int index = random.nextInt(store.size());
        return store.get(index);
    }
}