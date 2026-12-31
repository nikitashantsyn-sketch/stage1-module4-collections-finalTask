package com.epam.mjc.collections.combined;

import java.util.*;
import java.util.stream.Collectors;

public class MapFromKeysCreator {
    public Map<Integer, Set<String>> createMap(Map<String, Integer> sourceMap) {
        Map<Integer, Set<String>> setMap = new HashMap<>();
        Set<Integer> setInt = new HashSet<>();
        Set<String> setStr = new HashSet<>();
        for (Map.Entry<String, Integer> entry : sourceMap.entrySet()){
            setInt.add(entry.getKey().length());
            setStr.add(entry.getKey());

        }
        for (int n : setInt) {
            var set = setStr.stream().filter(x -> x.length() == n).collect(Collectors.toSet());
            if(set.size() >0)
            setMap.put(n, set);
        }
        return setMap;
    }
}
