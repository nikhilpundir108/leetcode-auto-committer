/*
 * Problem: Implement Queue using Stacks (LeetCode #232)
 * Difficulty: Easy
 * Language: Java
 * Runtime: 0 ms (Beats 100.00%)
 * Memory: 42.6 MB (Beats 23.09%)
 * Solved At: 2026-12-05 18:46:00 IST
 * Link: https://leetcode.com/problems/implement-queue-using-stacks/
 */

class MyQueue {
    Stack<Integer> s1;
    Stack<Integer> s2;

    public MyQueue() {
        s1 = new Stack<>();
        s2 = new Stack<>();
    }

    public void push(int x) {
        s1.push(x);
    }

    public int pop() {
        if (!s1.isEmpty()) {
            while (s1.size() != 1) {
                s2.add(s1.pop());
            }
            int k = s1.pop();
            while (!s2.isEmpty()) {
                s1.add(s2.pop());
            }
            return k;
        }
        return -1;
    }

    public int peek() {
        if (!s1.isEmpty()) {
            while (s1.size() != 1) {
                s2.add(s1.pop());
            }
            int k = s1.peek();
            while (!s2.isEmpty()) {
                s1.add(s2.pop());
            }
            return k;
        }
        return -1;
    }

    public boolean empty() {
        return s1.isEmpty();
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */