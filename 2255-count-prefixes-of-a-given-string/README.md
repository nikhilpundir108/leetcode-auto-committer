# [2255. Count Prefixes of a Given String](https://leetcode.com/problems/count-prefixes-of-a-given-string/)

## Difficulty: `Easy` | Topics: `Array` `String`

---

## 📝 Problem Statement

You are given a string array `words` and a string `s`, where `words[i]` and `s` comprise only of **lowercase English letters**.

Return *the **number of strings** in* `words` *that are a **prefix** of* `s`.

A **prefix** of a string is a substring that occurs at the beginning of the string. A **substring** is a contiguous sequence of characters within a string.

 

**Example 1:**

```
Input: words = ["a","b","c","ab","bc","abc"], s = "abc"
Output: 3
Explanation:
The strings in words which are a prefix of s = "abc" are:
"a", "ab", and "abc".
Thus the number of strings in words which are a prefix of s is 3.
```

**Example 2:**

```
Input: words = ["a","a"], s = "aa"
Output: 2
Explanation:
Both of the strings are a prefix of s. 
Note that the same string can occur multiple times in words, and it should be counted each time.
```

 

**Constraints:**

	- `1 <= words.length <= 1000`

	- `1 <= words[i].length, s.length <= 10`

	- `words[i]` and `s` consist of lowercase English letters **only**.

---

## 📈 Submission Details

- **Language:** Java
- **Runtime:** 1 ms (Beats 97.84%)
- **Memory:** 44 MB (Beats 91.85%)
- **Submission Date:** 2026-12-19 14:29:23 IST
- **LeetCode Link:** [View Problem](https://leetcode.com/problems/count-prefixes-of-a-given-string/)
