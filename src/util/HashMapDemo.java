package util;

import java.util.*;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, String> h = new HashMap<>();
        h.put(101, "Laptop");
        System.out.println(h.get(101));
        System.out.println(h.remove(101));
        System.out.println(h.containsKey(101));
    }
}
