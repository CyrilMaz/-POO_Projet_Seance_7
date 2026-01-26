package models;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
  private final Map<String,Integer> items = new HashMap<>();

  public synchronized void addItem(String key, int amount) {
    if (key == null || amount <= 0) return;
    int prev = items.getOrDefault(key, 0);
    items.put(key, prev + amount);
  }

  public synchronized boolean consumeItem(String key) {
    int c = items.getOrDefault(key, 0);
    if (c <= 0) return false;
    items.put(key, c - 1);
    return true;
  }

  public int getQuantity(String key) {
    return items.getOrDefault(key, 0);
  }

  public Map<String,Integer> getItems() {
    return items; // map mutable retournée pour permettre les mises à jour directes si nécessaire
  }
}
