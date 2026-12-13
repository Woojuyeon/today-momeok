package model.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Guest implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String name;
    private final List<Integer> likes;
    private final List<Integer> hates;
    private final List<String> likeNames;
    private final List<String> hateNames;

    public Guest(String name, List<Integer> likes, List<Integer> hates, List<String> likeNames, List<String> hateNames) {
        this.name = name;
        this.likes = new ArrayList<>(likes);
        this.hates = new ArrayList<>(hates);
        this.likeNames = new ArrayList<>(likeNames);
        this.hateNames = new ArrayList<>(hateNames);
    }

    public String getName() { return name; }
    public List<Integer> getLikes() { return new ArrayList<>(likes); }
    public List<String> getLikeNames() { return new ArrayList<>(likeNames); }
    public List<String> getHateNames() { return new ArrayList<>(hateNames); }
    public List<Integer> getHates() { return new ArrayList<>(hates); }
}
