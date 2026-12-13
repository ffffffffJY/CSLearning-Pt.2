package main;

import java.util.HashSet;
import java.util.TreeMap;

public class SynsetSeries extends TreeMap<Integer, HashSet<String>> {

    public SynsetSeries() {
        super();
    }

    public SynsetSeries(TreeMap<Integer, HashSet<String>> map) {
        super(map);
    }

    public HashSet<Integer> getSerialNumbers(String word) {
        HashSet<Integer> ret = new HashSet<>();
        for (Integer i : this.keySet()) {
            if (this.get(i).contains(word)) {
                ret.add(i);
            }
        }
        return ret;
    }
}
