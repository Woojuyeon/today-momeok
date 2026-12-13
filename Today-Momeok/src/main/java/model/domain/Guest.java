package model.domain;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Guest implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String name;
    private final Map<Integer, String> likes;
    private final Map<Integer, String> hates;

    public Guest() {
        this(null, new LinkedHashMap<>(), new LinkedHashMap<>());
    }

    private Guest(String name, Map<Integer, String> likes, Map<Integer, String> hates) {
        this.name = name;
        this.likes = new LinkedHashMap<>(likes);
        this.hates = new LinkedHashMap<>(hates);
    }

    public synchronized boolean contains(int id) {
        return likes.containsKey(id) || hates.containsKey(id);
    }

    public synchronized boolean add(boolean like, List<Food> foods) {
        if (foods.isEmpty() || foods.stream().anyMatch(food -> contains(food.getFoodId()))) return false;
        Map<Integer, String> selected = like ? likes : hates;
        foods.forEach(food -> selected.put(food.getFoodId(), food.getFoodName()));
        return true;
    }

    public synchronized boolean delete(boolean like, int id) {
        return (like ? likes : hates).remove(id) != null;
    }

    public synchronized List<Integer> ids(boolean like) {
        return new ArrayList<>((like ? likes : hates).keySet());
    }

    public synchronized Guest withName(String name) {
        return new Guest(name, likes, hates);
    }

    public String getName() { return name; }
    public synchronized List<Integer> getLikes() { return new ArrayList<>(likes.keySet()); }
    public synchronized List<Integer> getHates() { return new ArrayList<>(hates.keySet()); }
    public synchronized List<String> getLikeNames() { return new ArrayList<>(likes.values()); }
    public synchronized List<String> getHateNames() { return new ArrayList<>(hates.values()); }
}
