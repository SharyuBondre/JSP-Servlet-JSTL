package com.example.crud;

import java.util.*;

public class ItemRepository {
    private static List<Item> items = new ArrayList<>();
    private static int counter = 1;

    public static List<Item> findAll() {
        return items;
    }

    public static void add(String name) {
        items.add(new Item(counter++, name));
    }

    public static Item findById(int id) {
        return items.stream().filter(i -> i.getId() == id).findFirst().orElse(null);
    }

    public static void update(int id, String name) {
        Item item = findById(id);
        if (item != null) item.setName(name);
    }

    public static void delete(int id) {
        items.removeIf(i -> i.getId() == id);
    }
}
