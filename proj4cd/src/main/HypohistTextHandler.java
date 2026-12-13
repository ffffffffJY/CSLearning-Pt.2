package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class HypohistTextHandler extends NgordnetQueryHandler {
    WordNet wordnet;
    NGramMap ngm;

    public HypohistTextHandler(WordNet wordnet, NGramMap ngm) {
        this.wordnet = wordnet;
        this.ngm = ngm;
    }

    @Override
    public String handle(NgordnetQuery q) {
        List<String> words = q.words();
        int startYear = q.startYear();
        int endYear = q.endYear();
        int k = q.k();
        List<String> ret;
        HashSet<String> results = wordnet.getHyponymsMultiple(words);
        if (k == 0) {
            ret = new ArrayList<>(results);
            ret.sort(String::compareTo);
        } else {
            ret = new ArrayList<>(results);
            ret.removeIf(w -> ngm.summedCountHistory(w, startYear, endYear) == 0.0);
            ngm.sortByCount(ret, startYear, endYear);
            if (ret.size() > k) {
                ret = ret.subList(0, k);
            }
            ret.sort(String::compareTo);
        }

        StringBuilder response = new StringBuilder();
        for (String word : ret) {
            response.append(word);
            response.append(": ");
            TimeSeries wordHistory = ngm.weightHistory(word, startYear, endYear);
            response.append(wordHistory.toString());
            response.append("\n");
        }
        return response.toString();
//        return "hello i am hypohist";
    }
}
