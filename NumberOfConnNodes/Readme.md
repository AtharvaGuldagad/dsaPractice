# Number of Connected Components in an Undirected Graph

## Intuition

### Graph Traversal & Component Counting via Primitive `boolean[]`

Counting connected components in an undirected graph follows the exact same underlying principle as *Number of Islands*, generalized from a 2D grid to an arbitrary adjacency list:

1. **Undirected Adjacency List (`adj`):** Because edges are bidirectional, each `[u, v]` pair adds `v` to `u`'s neighbors and `u` to `v`'s neighbors, allowing traversal in either direction.
2. **Outer Loop over All Vertices (`0` to `n - 1`):** Unlike *Graph Valid Tree*—which only needs a single traversal from node `0`—a disconnected graph may contain isolated nodes or multiple separate clusters. Iterating through every vertex `node` from `0` to `n - 1` ensures no disconnected component is missed.
3. **Eager Visited Marking (`boolean[] visit`):** Using a primitive `boolean[n]` array instead of `Set<Integer>` eliminates `Integer` autoboxing and `HashSet` hashing overhead. Every time the outer loop encounters `!visit[node]`, we have discovered a brand-new component, increment `res++`, and launch `dfs` to mark every reachable node in that cluster as visited.
4. **Alternative Pattern (Union-Find):** When edges arrive dynamically or you want to avoid building an adjacency list and recursion stack altogether, **Disjoint Set Union (Union-Find)** starts with `components = n` and decrements `components--` every time `union(u, v)` merges two previously disjoint sets.

---

## Step-by-Step Guide

1. **Initialize Graph & Visited State:**
* Allocate `adj` with `n` empty `ArrayList`s and `boolean[] visit = new boolean[n]`.
* For each edge `[u, v]` in `edges`, append `v` to `adj.get(u)` and `u` to `adj.get(v)`.


2. **Scan All Vertices (`0` to `n - 1`):**
* Initialize `res = 0`.
* Loop `node` from `0` to `n - 1`:
* If `!visit[node]`:
* Run `dfs(adj, visit, node)` to mark all nodes in the current connected component.
* Increment `res++`.






3. **Recursive DFS Traversal (`dfs`):**
* Set `visit[node] = true`.
* For each neighbor `nei` in `adj.get(node)`:
* If `!visit[nei]`, recurse via `dfs(adj, visit, nei)`.




4. **Return Component Count:**
* Return `res`.



---

## Complexity Analysis

* **Time Complexity:** **$O(V + E)$**
* Where $V$ is `n` (number of vertices) and $E$ is `edges.length` (number of edges). Constructing the adjacency list takes $O(V + E)$, and each vertex and undirected edge is visited once across all DFS calls.


* **Space Complexity:** **$O(V + E)$**
* `adj` stores $V$ lists and $2E$ directed half-edges, `visit` uses $O(V)$ boolean memory, and the DFS call stack reaches a maximum depth of $O(V)$ in the worst case (a single linear path). *(Union-Find reduces auxiliary space to $O(V)$ by avoiding the adjacency list).*