# 📚 Important Java Collections for DSA Problems

---

## 1. List Interface
Used for **ordered** collections (like arrays).

### Implementations:
- **`ArrayList`**: Dynamic array.  
  - ✅ Fast random access – **O(1)**
  - ❌ Slow insert/delete in middle – **O(n)**

- **`LinkedList`**: Doubly linked list.  
  - ✅ Fast insert/delete at head/tail – **O(1)**
  - ❌ Slow random access – **O(n)**

### Use Cases:
- Dynamic arrays
- Stack/Queue implementation
- Maintaining insertion order

---

## 2. Set Interface
Used for **unique** elements only.

### Implementations:
- **`HashSet`**: Backed by hash table  
  - 🔹 O(1) for add, remove, contains (average)

- **`LinkedHashSet`**: Maintains insertion order  
  - 🔹 Similar to HashSet in performance

- **`TreeSet`**: Sorted set (Red-Black Tree)  
  - 🔹 O(log n) for operations

### Use Cases:
- Removing duplicates
- Fast existence check
- Sorted unique elements

---

## 3. Map Interface
Stores **key-value pairs**.

### Implementations:
- **`HashMap`**: Unordered  
  - ✅ Fast get/put – **O(1)** average

- **`LinkedHashMap`**: Maintains insertion order

- **`TreeMap`**: Sorted by keys (Red-Black Tree)  
  - 🔹 O(log n) operations

### Use Cases:
- Frequency counting
- Caching (e.g., LRU)
- Mapping elements to values

---

## 4. Queue Interface
Used for **FIFO** operations.

### Implementations:
- **`LinkedList`**: Implements `Queue`
- **`PriorityQueue`**: Min-heap (default)  
  - 🔹 O(log n) insert/remove

### Use Cases:
- BFS (Breadth-First Search)
- Dijkstra’s Algorithm
- Task scheduling

---

## 5. Deque Interface
**Double-ended queue** — supports insert/remove at both ends.

### Implementation:
- **`ArrayDeque`**: Resizable array, no capacity limit  
  - ✅ O(1) for insert/remove at both ends

### Use Cases:
- Stack (LIFO)
- Sliding window problems
- Palindrome checks

---

## 6. Stack (Legacy Class)
- **`Stack<E>`**: Extends `Vector`  
  - ❗ Prefer `ArrayDeque` for stack behavior.

### Use Cases:
- Expression evaluation
- Parentheses matching
- DFS (Depth-First Search)

---

## 7. Useful Utility Methods
From `Collections` and `Arrays`:

- `Collections.sort()`, `Collections.reverse()`, `Collections.shuffle()`
- `Arrays.sort()`
- `Collections.binarySearch()`
- `Collections.max()`, `Collections.min()`

---

## 🔢 Summary Table

| Collection     | Use Case                            | Time Complexity (avg) |
|----------------|-------------------------------------|------------------------|
| `ArrayList`    | Random access, dynamic array        | O(1) access            |
| `LinkedList`   | Queue/Stack, fast insert/removal    | O(1) insert/delete     |
| `HashSet`      | Unique elements                     | O(1) lookup            |
| `TreeSet`      | Sorted unique elements              | O(log n) operations    |
| `HashMap`      | Key-value mapping                   | O(1) lookup            |
| `TreeMap`      | Sorted map                          | O(log n) operations    |
| `PriorityQueue`| Min/Max heap                        | O(log n)               |
| `ArrayDeque`   | Stack/Deque                         | O(1) insert/remove     |

---

## 🧠 DSA Tips with Java
- Practice on platforms like LeetCode, GFG, Codeforces using these collections.
- Understand the **time complexity** of each structure.
- Choose the right data structure based on the problem requirements.

| Use Case                          | Collection           | Why                               |
| --------------------------------- | -------------------- | --------------------------------- |
| Fast random access                | `ArrayList`          | O(1) get(index)                   |
| Insert/remove at both ends        | `ArrayDeque`         | O(1) add/removeFirst/Last         |
| Unique elements (unordered)       | `HashSet`            | No duplicates, fast lookup        |
| Unique elements (sorted)          | `TreeSet`            | Sorted order, O(log n) operations |
| Key-value pairs (unordered)       | `HashMap`            | O(1) put/get                      |
| Key-value pairs (insertion order) | `LinkedHashMap`      | Maintains insertion order         |
| Key-value pairs (sorted keys)     | `TreeMap`            | Auto-sorted keys, range queries   |
| FIFO Queue                        | `Queue` (LinkedList) | For BFS, order-sensitive tasks    |
| Priority Queue (min/max heap)     | `PriorityQueue`      | Auto-sorted by priority           |
| Stack (LIFO)                      | `ArrayDeque`         | Efficient push/pop                |
