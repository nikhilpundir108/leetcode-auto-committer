# [4126. Count Valid K-Distance Strings](https://leetcode.com/problems/count-valid-k-distance-strings/)

## Difficulty: `Medium` | Topics: `None`

---

## 📝 Problem Statement

You are given two integers `n` and `k`.

A string `s` of length `n` consisting of lowercase English letters is **valid** if `s[i]` and `s[i + k]` are **different** for every index `0 
**Input:** n = 3, k = 1

**Output:** 16250

**Explanation:**

	- At index 0, we can have 26 options, from `'a'` to `'z'`.

	- At index 1, we can have 25 options, from `'a'` to `'z'` except the character at index 0.

	- At index 2, we can have 25 options, from `'a'` to `'z'` except the character at index 1.

	- The total number of valid strings is `26 * 25 * 25 = 16250`.

**Example 2:**

**Input:** n = 3, k = 2

**Output:** 16900

**Explanation:**

	- At index 0, we can have 26 options, from `'a'` to `'z'`.

	- At index 1, we can have 26 options, from `'a'` to `'z'`.

	- At index 2, we can have 25 options since it must be different from the character at index 0.

	- The total number of valid strings is `26 * 26 * 25 = 16900`.

 

**Constraints:**

	- `2 <= n <= 10^5`

	- `1 <= k < n`

---

## 📈 Submission Details

- **Language:** Java
- **Runtime:** 35 ms (Beats 48.29%)
- **Memory:** 42.4 MB (Beats 23.89%)
- **Submission Date:** 2026-11-29 09:06:01 IST
- **LeetCode Link:** [View Problem](https://leetcode.com/problems/count-valid-k-distance-strings/)
