/*
 * Problem: Design HashMap (LeetCode #706)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 36 ms (Beats 33.26%)
 * Memory: 56.8 MB (Beats 56.26%)
 * Solved At: 2026-12-05 18:54:16 IST
 * Link: https://leetcode.com/problems/design-hashmap/
 */

class MyHashMap {
    int[] res;

    public MyHashMap() {
        res = new int[1000001];
        Arrays.fill(res, -1);
    }

    public void put(int key, int value) {
        res[key] = value;
    }

    public int get(int key) {
        return res[key];
    }

    public void remove(int key) {
        res[key] = -1;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */