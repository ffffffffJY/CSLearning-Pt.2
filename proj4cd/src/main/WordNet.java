package main;

import edu.princeton.cs.algs4.In;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class WordNet {
    SynsetSeries synsets;
    DirectedAcyclicGraph<Integer> hyponyms;

    public WordNet(String synsetsFilename, String hyponymsFilename) {
        In ss = new In(synsetsFilename);
        In hs = new In(hyponymsFilename);
        synsets = new SynsetSeries();
        hyponyms = new DirectedAcyclicGraph<>();

        while (!ss.isEmpty()) {
            String[] splitLine = ss.readLine().split(",");
            int number = Integer.parseInt(splitLine[0]);
            String[] words = splitLine[1].split(" ");
            HashSet<String> wordSet = new HashSet<>(Arrays.asList(words));
            synsets.put(number, wordSet);
        }

        while (!hs.isEmpty()) {
            String[] splitLine = hs.readLine().split(",");
            int hypernym = Integer.parseInt(splitLine[0]);
            hyponyms.addVertex(hypernym);
            for (int i = 1; i < splitLine.length; i++) {
                int hyponym = Integer.parseInt(splitLine[i]);
                hyponyms.addVertex(hyponym);
                hyponyms.addDir(hypernym, hyponym);
            }
        }
    }

    public HashSet<String> getHyponymsSingle(String word) {
        HashSet<String> ret = new HashSet<>();
        HashSet<Integer> nums = synsets.getSerialNumbers(word);
        for (int number : nums) {
            ret.addAll(synsets.get(number));
            ArrayList<Integer> hyponymsNum = this.hyponyms.getChildren(number);
            for (int num : hyponymsNum) {
                ret.addAll(synsets.get(num));
            }
        }
        return ret;
    }

    public HashSet<String> getHyponymsMultiple(List<String> words) {
        HashSet<String> ret = new HashSet<>();
        if (words == null || words.isEmpty()) {
            return ret;
        }
        ret = getHyponymsSingle(words.getFirst());
        for (int i = 1; i < words.size(); i++) {
            HashSet<String> temp = getHyponymsSingle(words.get(i));
            ret.removeIf(w -> !temp.contains(w));
        }
        return ret;
    }

}
