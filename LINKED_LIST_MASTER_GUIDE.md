# 🎯 Complete Linked List Master Guide (Java)

**For complete beginners.** No prior linked list knowledge assumed.

**Code to run and experiment:**
- `src/LinkedList/SinglyLinkedList.java` — all singly list operations with comments
- `src/LinkedList/DoublyLinkedList.java` — doubly linked list with head & tail
- `src/LinkedList/LeetCodeSolutions.java` — LeetCode-style solutions (ListNode with `.val`)

---

# PART 1: CORE CONCEPTS

## 1.1 What is a Linked List?

A **linked list** is a linear data structure where elements are **not stored in contiguous (side-by-side) memory**. Instead, each element is stored in a **node**, and each node has:
- **Data** (the value)
- **A reference (link)** to the next node

Think of it as a **chain**: each link knows only about the next link.

```
  Node 1        Node 2        Node 3        Node 4
┌─────────┐   ┌─────────┐   ┌─────────┐   ┌─────────┐
│ 10 | ●─┼──►│ 20 | ●─┼──►│ 30 | ●─┼──►│ 40 | ●─┼──► NULL
└─────────┘   └─────────┘   └─────────┘   └─────────┘
   data          data          data          data
   + next        + next        + next        + next
```

---

## 1.2 Why Linked List When We Have Arrays?

| Aspect | Array | Linked List |
|--------|--------|-------------|
| **Size** | Fixed at creation (in Java, ArrayList grows but involves copying) | Grows/shrinks easily by adding/removing nodes |
| **Insert at start** | Shift all elements → O(n) | Just change 1–2 references → O(1) |
| **Delete from start** | Shift all elements → O(n) | Change head → O(1) |
| **Memory** | One block; need contiguous space | Nodes can be anywhere in memory |
| **Access by index** | Direct: arr[5] → O(1) | Must traverse from head → O(n) |

**When to use Linked List:**
- You insert/delete at the **beginning** (or end, with a tail pointer) very often.
- You don’t need random access by index.
- Size changes a lot and you want to avoid resizing/copying.

---

## 1.3 Real-World Analogy

**Train / conga line:**
- Each person = **node** (data = name, next = person in front).
- You only know “who is in front of me.”
- To add someone at the start: new person points to current first; we call them the new first.
- No need to “move” everyone; just change who is “first.”

**Array** would be like a **parking lot**: cars are in fixed spots (indices). To add a car at spot 0, you’d have to move every car one spot.

---

## 1.4 Array vs Linked List (Summary)

```
ARRAY in memory (contiguous):
Index:  [0]   [1]   [2]   [3]
Addr:  1000  1004  1008  1012   ← consecutive addresses
Data:   10    20    30    40

LINKED LIST in memory (scattered):
Head ─► [10]─┐     [20]─┐     [30]─┐     [40]─►NULL
       addr:100   addr:500   addr:200   addr:900  ← not consecutive!
```

- **Array:** One block, index → direct address.
- **Linked list:** Many small blocks (nodes), connected by references (pointers).

---

## 1.5 Singly vs Doubly Linked List

**Singly Linked List (SLL)**  
Each node has: **data** and **next** (reference to next node only).

```
head
  │
  ▼
[10]──►[20]──►[30]──►[40]──►NULL
```

- Can go **forward only**.
- Less memory per node (one reference).

**Doubly Linked List (DLL)**  
Each node has: **prev**, **data**, **next**.

```
head                                                    tail
  │                                                       │
  ▼                                                       ▼
NULL◄──[10]◄──►[20]◄──►[30]◄──►[40]──►NULL
```

- Can go **forward and backward**.
- Delete a node when you already have a reference: O(1) (no need to find previous).
- More memory (two references per node).

---

## 1.6 Memory: Heap vs Stack (Simple)

- **Stack:** Where **local variables** and **method calls** live. When a method ends, its stack frame is removed.
- **Heap:** Where **objects** (including nodes) live. They stay until no one references them (then garbage collected).

When you write:
```java
Node n = new Node(10);
```
- `n` is a **reference variable** on the stack (holds an address).
- `new Node(10)` creates an **object on the heap**.
- `n` “points to” that object.

---

## 1.7 How Nodes Are Stored & How References Work

```
Step 1: Node a = new Node(10);
        Stack:  a ──────────► Heap: [ data=10, next=null ]

Step 2: Node b = new Node(20);
        Stack:  a ──► [10|null]    b ──► [20|null]

Step 3: a.next = b;
        Stack:  a ──► [10|●]──► [20|null] ◄── b
```

**Important:**  
- `a` and `b` are references (addresses).  
- `a.next = b` means “the next of the node that `a` points to should point to the same node as `b`.”  
- No “copying” of nodes; we only copy/assign references.

**ASCII: List with head**

```
head (reference on stack or in list object)
  │
  ▼
[ 10 | next ]──►[ 20 | next ]──►[ 30 | next ]──► null
   ▲                ▲                ▲
   │                │                │
  Heap            Heap             Heap
```

---

# PART 2: SINGLY LINKED LIST (FROM SCRATCH)

## 2.1 Class Structure & Inner Node Class

We need:
1. A **Node** class: holds `data` and `next`.
2. A **LinkedList** class: holds `head` (first node) and optionally `size`.

**Why inner Node class?**  
So that `Node` is used only by our list; we can make it private.

```java
public class SinglyLinkedList {
    private Node head;   // Reference to first node. Empty list → head is null.
    private int size;   // Number of nodes. Makes size O(1) and helps with index checks.

    // Inner class: one element of the list
    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Constructor: create an empty list
    public SinglyLinkedList() {
        this.head = null;
        this.size = 0;
    }
}
```

**Line by line:**
- `private Node head` → the only entry point to the list; if null, list is empty.
- `private int size` → we update it on add/delete so we don’t traverse to count.
- `private static class Node` → static so it doesn’t need an outer instance; only needs `data` and `next`.
- `Node(int data)` → sets data and leaves `next` as null (new node is not linked yet).
- Constructor sets `head = null` and `size = 0` for an empty list.

---

## 2.2 Basic Operations (Singly Linked List)

### 2.2.1 Print Linked List

**Purpose:** Print every node’s data from head to end.

**Idea:** Start at `head`, follow `next` until `null`; print each node’s data.

```java
public void print() {
    if (head == null) {
        System.out.println("List is empty");
        return;
    }
    Node current = head;
    while (current != null) {
        System.out.print(current.data + " -> ");
        current = current.next;
    }
    System.out.println("NULL");
}
```

**Dry run:** List: 10 → 20 → 30 → null  
- current = head (10); print "10 -> "; current = 20  
- current = 20; print "20 -> "; current = 30  
- current = 30; print "30 -> "; current = null  
- Exit. Print "NULL".

---

### 2.2.2 Add at First Position

**Purpose:** Insert a new node at the beginning.

**Idea:** New node’s `next` = current `head`; then `head` = new node.

```
Before:  head ──► [10]──►[20]──► null
After:   head ──► [5]──►[10]──►[20]──► null
                  new
```

```java
public void addFirst(int data) {
    Node newNode = new Node(data);
    newNode.next = head;   // New node points to old first (or null if list was empty)
    head = newNode;       // Head now points to new node
    size++;
}
```

---

### 2.2.3 Add at Last Position

**Purpose:** Insert at the end.

**Idea:** If list is empty, new node becomes head. Else, traverse to the last node (where `next == null`) and set `last.next = newNode`.

```java
public void addLast(int data) {
    Node newNode = new Node(data);
    if (head == null) {
        head = newNode;
        size++;
        return;
    }
    Node current = head;
    while (current.next != null) {
        current = current.next;
    }
    current.next = newNode;
    size++;
}
```

---

### 2.2.4 Add at Random Position (Index-Based)

**Purpose:** Insert at index `index` (0-based). So index 0 = first, 1 = second, etc.

**Idea:**  
- If index 0 → add first.  
- If index == size → add last.  
- Otherwise go to node at index `index - 1`, then insert new node between that node and its next.

**EACH LINE EXPLAINED:**

```java
public void addAtPosition(int data, int index) {
    // Line 1: If index is negative or beyond size, we cannot insert (valid: 0 to size inclusive)
    if (index < 0 || index > size) {
        System.out.println("Invalid index. Use 0 to " + size);
        return;  // Exit without changing the list
    }
    // Line 2: Inserting at start is already implemented in addFirst
    if (index == 0) {
        addFirst(data);
        return;
    }
    // Line 3: Inserting after last node = add at end
    if (index == size) {
        addLast(data);
        return;
    }
    // Line 4: We need to reach the node BEFORE the insertion point (at index-1)
    Node current = head;
    // Line 5: Loop (index-1) times so current lands on node at index (index-1)
    for (int i = 0; i < index - 1; i++) {
        current = current.next;  // Move one step forward each time
    }
    // Line 6: Create the new node with the given data
    Node newNode = new Node(data);
    // Line 7: New node must point to what is currently after 'current' (the node at 'index')
    newNode.next = current.next;
    // Line 8: The node before insertion point must now point to the new node
    current.next = newNode;
    size++;
}
```

**Dry run:** Add 25 at index 2 in list: 10 → 20 → 30 (size=3).  
- index=2: valid (0 ≤ 2 ≤ 3). Not 0, not 3.  
- current = head (node 10).  
- Loop: i=0 → current = 20; i=1 → current = 30? No: condition is i < index-1 = i < 1, so after i=0 we stop. current = node 20.  
- newNode(25). next = current.next = 30. So 25 → 30.  
- current.next = newNode → 20 → 25.  
- Final: 10 → 20 → 25 → 30. Size = 4.

---

### 2.2.5 Delete from First Position

**Purpose:** Remove the first node.

**Idea:** If empty, do nothing. Else `head = head.next` (head moves to second node; first is no longer referenced and can be GC’d).

```java
public void deleteFirst() {
    if (head == null) {
        System.out.println("List is empty");
        return;
    }
    head = head.next;
    size--;
}
```

---

### 2.2.6 Delete from Last Position

**Purpose:** Remove the last node.

**Idea:**  
- Empty → return.  
- Only one node → head = null.  
- Else: traverse to the **second-last** node (where `current.next.next == null`), then set `current.next = null`.

```java
public void deleteLast() {
    if (head == null) {
        System.out.println("List is empty");
        return;
    }
    if (head.next == null) {
        head = null;
        size--;
        return;
    }
    Node current = head;
    while (current.next.next != null) {
        current = current.next;
    }
    current.next = null;
    size--;
}
```

---

### 2.2.7 Delete from Random Position (Index-Based)

**Purpose:** Remove node at given index (0-based).

**Idea:**  
- Invalid index → return.  
- Index 0 → delete first.  
- Else: go to node at `index - 1`, then set `current.next = current.next.next` (skip the node at index).

```java
public void deleteAtPosition(int index) {
    if (head == null) {
        System.out.println("List is empty");
        return;
    }
    if (index < 0 || index >= size) {
        System.out.println("Invalid index");
        return;
    }
    if (index == 0) {
        deleteFirst();
        return;
    }
    Node current = head;
    for (int i = 0; i < index - 1; i++) {
        current = current.next;
    }
    current.next = current.next.next;
    size--;
}
```

---

### 2.2.8 Delete Node with Given Value (First Occurrence)

**Purpose:** Remove the first node whose `data` equals `value`.

**Idea:**  
- Empty → return.  
- If head has the value → delete first.  
- Else: walk with `current` and keep track of `prev`; when `current.data == value`, do `prev.next = current.next`.

```java
public void deleteByValue(int value) {
    if (head == null) return;
    if (head.data == value) {
        head = head.next;
        size--;
        return;
    }
    Node current = head;
    while (current.next != null) {
        if (current.next.data == value) {
            current.next = current.next.next;
            size--;
            return;
        }
        current = current.next;
    }
    System.out.println("Value not found: " + value);
}
```

---

### 2.2.9 Search an Element

**Purpose:** Return true if `value` exists in the list.

```java
public boolean search(int value) {
    Node current = head;
    while (current != null) {
        if (current.data == value) return true;
        current = current.next;
    }
    return false;
}
```

---

### 2.2.10 Find Length

**Purpose:** Return number of nodes. We already maintain `size`; alternatively we can count by traversing.

```java
public int getSize() {
    return size;
}

// Without size variable:
public int length() {
    int count = 0;
    Node current = head;
    while (current != null) {
        count++;
        current = current.next;
    }
    return count;
}
```

---

### 2.2.11 Check if Empty

```java
public boolean isEmpty() {
    return head == null;
}
```

---

## 2.3 Special Insertions (Singly)

### Insert After a Node with Value X

**Purpose:** Insert `data` after the first node whose value is X.

```java
public void insertAfter(int x, int data) {
    Node current = head;
    while (current != null) {
        if (current.data == x) {
            Node newNode = new Node(data);
            newNode.next = current.next;
            current.next = newNode;
            size++;
            return;
        }
        current = current.next;
    }
    System.out.println("Value " + x + " not found");
}
```

---

### Insert Before a Node with Value X

**Purpose:** Insert `data` before the first node whose value is X.

**Idea:** If head has value X, add first. Else walk with `current` and when `current.next.data == x`, insert between `current` and `current.next`.

```java
public void insertBefore(int x, int data) {
    if (head == null) return;
    if (head.data == x) {
        addFirst(data);
        return;
    }
    Node current = head;
    while (current.next != null) {
        if (current.next.data == x) {
            Node newNode = new Node(data);
            newNode.next = current.next;
            current.next = newNode;
            size++;
            return;
        }
        current = current.next;
    }
    System.out.println("Value " + x + " not found");
}
```

---

## 2.4 Traversal

### Forward (already done in print)

Same as `print`: start at `head`, follow `next` until null.

### Print in Reverse (Recursion)

**Idea:** To print reverse, we want “rest of list in reverse” then “current node.” So: recurse on `node.next`, then print `node.data`.

```java
public void printReverse() {
    printReverseHelper(head);
    System.out.println("NULL");
}

private void printReverseHelper(Node node) {
    if (node == null) return;
    printReverseHelper(node.next);
    System.out.print(node.data + " -> ");
}
```

**Dry run:** List 10 → 20 → 30.  
- printReverseHelper(10): recurse printReverseHelper(20)  
  - printReverseHelper(20): recurse printReverseHelper(30)  
    - printReverseHelper(30): recurse printReverseHelper(null) → return  
    - print "30 -> "  
  - print "20 -> "  
- print "10 -> "  
Output: 30 -> 20 -> 10 -> NULL

---

## 2.5 Advanced (Beginner Friendly)

### Convert Array to Singly Linked List

```java
public static SinglyLinkedList fromArray(int[] arr) {
    SinglyLinkedList list = new SinglyLinkedList();
    for (int val : arr) {
        list.addLast(val);
    }
    return list;
}
```

---

### Remove Duplicates from SORTED Singly Linked List

**Idea:** For each node, if `current.data == current.next.data`, skip next: `current.next = current.next.next`. Else move forward.

```java
public void removeDuplicatesSorted() {
    if (head == null || head.next == null) return;
    Node current = head;
    while (current.next != null) {
        if (current.data == current.next.data) {
            current.next = current.next.next;
            size--;
        } else {
            current = current.next;
        }
    }
}
```

---

### Find Middle of Linked List (Tortoise-Hare)

**Idea:** Slow moves 1 step, fast moves 2 steps. When fast reaches end, slow is at middle.

```java
public Node getMiddle() {
    if (head == null) return null;
    Node slow = head;
    Node fast = head;
    while (fast.next != null && fast.next.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;  // For even length, returns first of the two middle nodes
}
```

---

### Reverse a Singly Linked List (Iterative)

**Idea:** Use three references: `prev`, `current`, `next`. For each node, save next, reverse link (current.next = prev), then move prev and current one step forward.

```java
public void reverse() {
    Node prev = null;
    Node current = head;
    while (current != null) {
        Node next = current.next;  // Save next
        current.next = prev;       // Reverse link
        prev = current;
        current = next;
    }
    head = prev;
}
```

**Dry run:** 10 → 20 → 30 → null  
- prev=null, curr=10; next=20; 10.next=null; prev=10, curr=20  
- next=30; 20.next=10; prev=20, curr=30  
- next=null; 30.next=20; prev=30, curr=null  
- head=30. List: 30→20→10→null.

---

### Detect Cycle (Conceptual)

**Idea:** If there is a cycle, a fast pointer (2 steps) will eventually meet the slow pointer (1 step). If fast reaches null, no cycle.

```java
public boolean hasCycle() {
    if (head == null) return false;
    Node slow = head;
    Node fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) return true;
    }
    return false;
}
```

(To build a list with cycle in practice you’d set some node’s `next` to an earlier node.)

---

# PART 3: DOUBLY LINKED LIST (FROM SCRATCH)

## 3.1 Extra Pointers & Comparison

**Node:** `prev`, `data`, `next`.  
**List:** We keep `head` and often `tail` (last node) for O(1) add/delete at end.

**Advantages of DLL:**
- Can traverse backward.
- Delete a node when you have a reference to it in O(1) (use `prev` to unlink).
- Add/remove at both ends in O(1) with head and tail.

**Disadvantages:**
- More memory (two references per node).
- Slightly more complex pointer updates.

---

## 3.2 Doubly Linked List Implementation (Structure)

```java
public class DoublyLinkedList {
    private Node head;
    private Node tail;
    private int size;

    private static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    public DoublyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }
}
```

---

## 3.3 Doubly Linked List Operations

### Print Forward

```java
public void printForward() {
    if (head == null) {
        System.out.println("List is empty");
        return;
    }
    Node current = head;
    while (current != null) {
        System.out.print(current.data + " <-> ");
        current = current.next;
    }
    System.out.println("NULL");
}
```

### Print Reverse (using tail)

```java
public void printReverse() {
    if (tail == null) {
        System.out.println("List is empty");
        return;
    }
    Node current = tail;
    while (current != null) {
        System.out.print(current.data + " <-> ");
        current = current.prev;
    }
    System.out.println("NULL");
}
```

### Add at First

**Pointer moves:** New node’s next = head; if head existed, head.prev = new node; head = new node; if list was empty, tail = new node.

```java
public void addFirst(int data) {
    Node newNode = new Node(data);
    if (head == null) {
        head = tail = newNode;
        size++;
        return;
    }
    newNode.next = head;
    head.prev = newNode;
    head = newNode;
    size++;
}
```

### Add at Last

```java
public void addLast(int data) {
    Node newNode = new Node(data);
    if (tail == null) {
        head = tail = newNode;
        size++;
        return;
    }
    tail.next = newNode;
    newNode.prev = tail;
    tail = newNode;
    size++;
}
```

### Add at Random Position (Index)

**Idea:** Index 0 → add first. Index == size → add last. Else traverse to the node that will become the "next" of the new node (call it `current`). Insert newNode **before** current:

**Pointer movements (DLL):**
1. `newNode.prev = current.prev` — new node’s previous is the node before current.
2. `newNode.next = current` — new node’s next is current.
3. `current.prev.next = newNode` — the node before current must now point next to newNode.
4. `current.prev = newNode` — current’s previous is now newNode.

```
Before:  ... <-> (current.prev) <-> (current) <-> ...
After:   ... <-> (current.prev) <-> (newNode) <-> (current) <-> ...
```

```java
public void addAtPosition(int data, int index) {
    if (index < 0 || index > size) {
        System.out.println("Invalid index");
        return;
    }
    if (index == 0) { addFirst(data); return; }
    if (index == size) { addLast(data); return; }
    Node current = head;
    for (int i = 0; i < index; i++) {
        current = current.next;
    }
    Node newNode = new Node(data);
    newNode.prev = current.prev;
    newNode.next = current;
    current.prev.next = newNode;
    current.prev = newNode;
    size++;
}
```

### Delete from First

```java
public void deleteFirst() {
    if (head == null) return;
    if (head == tail) {
        head = tail = null;
        size--;
        return;
    }
    head = head.next;
    head.prev = null;
    size--;
}
```

### Delete from Last

```java
public void deleteLast() {
    if (tail == null) return;
    if (head == tail) {
        head = tail = null;
        size--;
        return;
    }
    tail = tail.prev;
    tail.next = null;
    size--;
}
```

### Delete at Position / Delete by Value

Same ideas as SLL: traverse to the node (or its previous), then update `prev` and `next` of neighbors. With DLL you have direct access to `current.prev`, so no need for a separate “previous” variable when deleting `current`.

### Convert Array to Doubly Linked List

```java
public static DoublyLinkedList fromArray(int[] arr) {
    DoublyLinkedList list = new DoublyLinkedList();
    for (int val : arr) list.addLast(val);
    return list;
}
```

(Full code for all DLL operations is in `DoublyLinkedList.java`.)

---

# PART 4: EDGE CASES & MISTAKES

## 4.1 When List is Empty

- **head (and tail) must be null.**  
- Before any operation that uses `head` or traverses, check `head == null` (and for DLL, tail).  
- Add first/last: new node becomes both head and tail (DLL).

## 4.2 When List Has Only One Node

- That node is both first and last.  
- Delete first/last: after delete, set head (and tail) to null.  
- In SLL delete last: `head.next == null` → set `head = null`.

## 4.3 Common Beginner Mistakes

1. **Forgetting null check:** Calling `head.next` when `head` might be null → NullPointerException.  
2. **Wrong loop for “last node”:** Use `current.next != null` to stop at last; if you use `current != null` you end up past the last node.  
3. **Losing the list:** When reversing or inserting, overwriting `head` or references without saving the next node first.  
4. **Off-by-one in index:** 0-based vs 1-based: be consistent. “Position 1” often means index 0.

## 4.4 NullPointerException Causes

- Accessing `current.next` or `current.prev` when `current` is null.  
- Accessing `head` or `tail` when list is empty.  
- After delete: not updating head/tail when list becomes empty or when deleting first/last.

## 4.5 Off-by-One Index Errors

- “Insert at position k” (1-based): position 1 = first = index 0. So index = k - 1.  
- “Insert at index i” (0-based): traverse to node at index i-1 (for SLL) then insert after it.  
- Loop bounds: to reach index `i` start at head and move `i` times; to reach “node before index i” move `i-1` times.

---

# PART 5: LEETCODE PREPARATION

## 5.1 Reverse Linked List (LeetCode 206)

**Problem:** Given the head of a singly linked list, reverse the list and return the new head.

**Approach:** Iterative: prev = null, current = head. For each node, save next, set current.next = prev, then move prev and current forward. At end, new head is prev.

**Time O(n), Space O(1).**

```java
public ListNode reverseList(ListNode head) {
    ListNode prev = null;
    ListNode curr = head;
    while (curr != null) {
        ListNode next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
    }
    return prev;
}
```

---

## 5.2 Remove Duplicates from Sorted List (LeetCode 83)

**Problem:** Given sorted linked list, delete all duplicates so each value appears once.

**Approach:** For each node, while current.next != null && current.data == current.next.data, set current.next = current.next.next. Else move current forward.

**Time O(n), Space O(1).**

```java
public ListNode deleteDuplicates(ListNode head) {
    ListNode current = head;
    while (current != null && current.next != null) {
        if (current.val == current.next.val) {
            current.next = current.next.next;
        } else {
            current = current.next;
        }
    }
    return head;
}
```

---

## 5.3 Middle of the Linked List (LeetCode 876)

**Problem:** Return the middle node (second middle if even length).

**Approach:** Slow and fast pointers. While fast != null && fast.next != null: slow = slow.next, fast = fast.next.next. Return slow.

**Time O(n), Space O(1).**

```java
public ListNode middleNode(ListNode head) {
    ListNode slow = head;
    ListNode fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;
}
```

---

## 5.4 Linked List Cycle (LeetCode 141)

**Problem:** Determine if the list has a cycle.

**Approach:** Floyd’s cycle detection: slow and fast. If they meet, there is a cycle. If fast reaches null, no cycle.

**Time O(n), Space O(1).**

```java
public boolean hasCycle(ListNode head) {
    if (head == null) return false;
    ListNode slow = head;
    ListNode fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) return true;
    }
    return false;
}
```

---

## 5.5 Merge Two Sorted Lists (LeetCode 21)

**Problem:** Merge two sorted linked lists into one sorted list.

**Approach:** Dummy node. Compare list1 and list2, attach the smaller to the result and move that list forward. Attach remaining.

**Time O(m+n), Space O(1).**

```java
public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
    ListNode dummy = new ListNode(-1);
    ListNode tail = dummy;
    while (list1 != null && list2 != null) {
        if (list1.val <= list2.val) {
            tail.next = list1;
            list1 = list1.next;
        } else {
            tail.next = list2;
            list2 = list2.next;
        }
        tail = tail.next;
    }
    tail.next = (list1 != null) ? list1 : list2;
    return dummy.next;
}
```

---

## 5.6 Delete Node in a Linked List (LeetCode 237)

**Problem:** You are given the node to delete (not the head). It is guaranteed not to be the tail. Delete it in O(1).

**Approach:** We can’t unlink the node without prev. So copy next’s value into this node and delete the next node instead.

```java
public void deleteNode(ListNode node) {
    node.val = node.next.val;
    node.next = node.next.next;
}
```

---

## 5.7 Palindrome Linked List (LeetCode 234) – Conceptual

**Problem:** Check if list reads same forward and backward.

**Approach:**  
1. Find middle (slow/fast).  
2. Reverse second half.  
3. Compare first half and reversed second half.  
4. (Optional) Restore second half.  
Time O(n), Space O(1).

---

# PART 6: INTERVIEW & REVISION

## 6.1 Common Interview Questions

- Reverse a linked list (iterative and recursive).  
- Detect cycle (Floyd).  
- Find middle (slow/fast).  
- Merge two sorted lists.  
- Remove duplicates (sorted list).  
- Delete node without head (copy next then delete next).  
- Palindrome (middle + reverse second half + compare).  
- Add two numbers represented as linked lists.  
- Intersection of two linked lists.

## 6.2 How to Explain Linked List in Interviews

- “A linked list is a linear structure where each node has data and a reference to the next (and optionally previous) node. Elements are not contiguous in memory. We keep a head (and optionally tail) to access the list. Insert/delete at beginning can be O(1); access by index is O(n).”

## 6.3 When to Use Singly vs Doubly

- **Singly:** Less memory, simple; use when you only need forward traversal and don’t need O(1) delete given a reference.  
- **Doubly:** When you need backward traversal, or when you often delete a node given only its reference (e.g. LRU cache).

## 6.4 Time Complexity (Typical)

| Operation        | Singly (with head only) | Singly (head+tail) | Doubly (head+tail) |
|-----------------|--------------------------|---------------------|---------------------|
| Access by index | O(n)                     | O(n)                | O(n)                |
| Add first       | O(1)                     | O(1)                | O(1)                |
| Add last        | O(n)                     | O(1)                | O(1)                |
| Delete first    | O(1)                     | O(1)                | O(1)                |
| Delete last     | O(n)                     | O(n)*               | O(1)                |
| Delete given ref| O(n)**                   | O(n)**              | O(1)                |

*Without tail you need to traverse to find last. **Need to find previous node unless we have prev (DLL).

## 6.5 Revision Checklist

- [ ] Explain what a linked list is and why we use it.  
- [ ] Draw memory diagram of nodes and references.  
- [ ] Implement SLL: add first/last, delete first/last, insert/delete at index, search, size.  
- [ ] Implement reverse (iterative).  
- [ ] Implement DLL with head and tail; add/delete at both ends.  
- [ ] Handle empty list and single-node list.  
- [ ] Solve: Reverse, Middle, Cycle, Merge Two Sorted, Delete Node, Remove Duplicates (sorted).  
- [ ] Explain time/space for each operation.

---

**End of Linked List Master Guide.**  
Use the accompanying `SinglyLinkedList.java` and `DoublyLinkedList.java` in `src/LinkedList/` to run and experiment with every operation.
