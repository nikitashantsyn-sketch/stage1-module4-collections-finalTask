package com.epam.mjc.collections.combined;

import java.util.*;
import java.util.stream.Collectors;

public class DeveloperProjectFinder {
    public List<String> findDeveloperProject(Map<String, Set<String>> projects, String developer) {
        List<String> projects1 = new ArrayList<>();
        for (Map.Entry<String, Set<String>> entry : projects.entrySet()){
            if(entry.getValue().contains(developer))
                projects1.add(entry.getKey());

        }

        return projects1.stream().sorted(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                if(o1.length() < o2.length())
                    return 1;
                if(o1.length() > o2.length())
                    return -1;
                return 0;
            }
        }).collect(Collectors.toList());
    }
}
