# Graph Valid Tree

## Intuition

### Graph-Theoretic Tree Properties & Undirected DFS Cycle Detection

An undirected graph with $n$ nodes is a valid tree if and only if it is **fully connected** and **acyclic**. Graph theory provides a powerful shortcut: any connected undirected graph with $n$ vertices has no cycles if and only if it contains **exact edge count $E = n - 1$**.

1. **Immediate Edge Count Guard (`edges.length != n - 1`):**
* If $E < n - 1$, the graph is guaranteed to be disconnected.
* If $E > n - 1$, the graph is guaranteed to contain at least one cycle.
* Checking `edges.length != n - 1` upfront rejects invalid structures in $O(1)$ time before allocating memory.


2. **Parent Tracking in Undirected DFS (`prev` parameter):**
* Because edges are bidirectional (`u <-> v`), traversing from `node` to `neig` naturally sees `node` in `neig`'s adjacency list. Skipping `neig == prev` prevents falsely flagging the immediate parent edge as a cycle.
* Any other visited neighbor encountered during traversal confirms a true back-edge (cycle).


3. **Full Connectivity Check (`visit.size() == n`):**
* Even when $E = n - 1$, a graph can consist of a disconnected component with a cycle and an isolated node (e.g., a triangle plus 1 isolated node has $n = 4, E = 3$). Verifying `visit.size() == n` after a single DFS from node `0` ensures every vertex belongs to one unified component.


4. **Memory Optimization (`boolean[]` vs. `Set<Integer>`):**
* Because vertices are labeled `0` through `n - 1`, replacing `Set<Integer> visit` with a primitive `boolean[] visit = new boolean[n]` and tracking a scalar `int count` eliminates `Integer` autoboxing and `HashSet` bucket overhead.



---

## Step-by-Step Guide

1. **Edge Count Filter:**
* If `edges.length != n - 1`, return `false` immediately.


2. **Build Undirected Adjacency List:**
* Initialize `adj` with $n$ empty `ArrayList`s.
* For each edge `[u, v]` in `edges`, add `v` to `adj.get(u)` and `u` to `adj.get(v)`.


3. **Run Cycle-Detecting DFS from Node `0` (`dfs(node, prev, visit, adj)`):**
* **Cycle Check:** If `visit.contains(node)`, a cycle exists—return `false`.
* **Mark Visited:** Add `node` to `visit`.
* **Explore Neighbors:** For each `neig` in `adj.get(node)`:
* Ignore the immediate parent (`if (neig == prev) continue;`).
* Recursively check `dfs(neig, node, visit, adj)`; propagate `false` immediately if a cycle is found.


* Return `true`.


4. **Verify Single Connected Component:**
* Return `visit.size() == n`.



---

## Complexity Analysis

* **Time Complexity:** **$O(V + E)$** (or **$O(N)$** since $E = N - 1$)
* Building the adjacency list takes $O(N)$ time, and DFS visits each vertex and each undirected edge at most once.


* **Space Complexity:** **$O(V + E)$** (or **$O(N)$**)
* The adjacency list stores $N$ lists and $2(N - 1)$ directed half-edges, `visit` stores up to $N$ vertices, and the recursion stack reaches $O(N)$ depth in the worst case (a single linear path).