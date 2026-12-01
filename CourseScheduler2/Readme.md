# Course Schedule II (DFS-Based Kahn's Topological Sort)

## Intuition

### In-Degree Reduction via DFS Traversal

Rather than standard post-order DFS topological sorting (which requires reversing the result list and maintaining a 3-state array for cycle detection), your solution implements a **recursive variant of Kahn's Algorithm**:

1. **Forward Dependency Edges (`prereq -> course`):** Unlike *Course Schedule I* where edges pointed from a course to its prerequisites, here `adj.get(pre[1]).add(pre[0])` directs edges from a prerequisite to the courses it unlocks. Simultaneously, `indegree[pre[0]]` counts how many prerequisites remain unmet for course `pre[0]`.
2. **Zero In-Degree Entry Points:** Any course with `indegree[i] == 0` has all prerequisites satisfied and can be taken immediately.
3. **Eager Pruning (`indegree[node]--`):** When `dfs(node)` runs, decrementing `indegree[node]` to `-1` marks `node` as visited so the outer `for` loop does not re-trigger `dfs(node)` later. As `node` completes, it decrements `indegree[nei]` for each dependent course `nei`, recursively triggering `dfs(nei)` the exact instant `indegree[nei]` reaches `0`.
4. **Cycle Detection via Output Length:** Nodes trapped inside a dependency cycle never reach `indegree == 0` and are never added to `op`. Checking `op.size() != numCourses` detects cycles cleanly in $O(1)$ time.
5. **Memory & Allocation Optimization:** You can write directly into `int[] res = new int[numCourses]` using a primitive `int idx = 0` pointer instead of boxing integers into `List<Integer> op` and copying them afterward.

---

## Step-by-Step Guide

1. **Initialize Graph & In-Degrees:**
* Allocate `adj` with `numCourses` empty `ArrayList`s and `indegree = new int[numCourses]`.
* For each `[course, prereq]` pair in `prereq`:
* Increment `indegree[course]++`.
* Add directed edge `prereq -> course` (`adj.get(prereq).add(course)`).




2. **Launch DFS from All Available Courses:**
* Loop `i` from `0` to `numCourses - 1`:
* If `indegree[i] == 0`, invoke `dfs(i)`.




3. **Recursive In-Degree Propagation (`dfs(int node)`):**
* Append `node` to `op`.
* Set `indegree[node]--` (changing `0` to `-1` to prevent duplicate outer-loop visits).
* For each neighbor `nei` in `adj.get(node)`:
* Decrement `indegree[nei]--`.
* If `indegree[nei] == 0`, recurse via `dfs(nei)`.




4. **Validate & Convert Result:**
* If `op.size() != numCourses`, a cycle exists—return `new int[0]`.
* Copy `op` into `int[] res` and return `res`.



---

## Complexity Analysis

* **Time Complexity:** **$O(V + E)$**
* Where $V$ is `numCourses` and $E$ is `prereq.length`. Building the graph takes $O(V + E)$, and each vertex enters `dfs` at most once (only when its `indegree` hits `0`), traversing each directed edge once.


* **Space Complexity:** **$O(V + E)$**
* `adj` stores $V$ lists and $E$ edges, `indegree` and `op` require $O(V)$ memory, and the recursion stack depth reaches $O(V)$ in the worst case (a linear chain of prerequisites).